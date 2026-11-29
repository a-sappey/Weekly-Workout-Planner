public class Main {

    public static void main(String[] args) {

        //for stat-summary feature, initialize now for ease of use later
        int Z5Time = 0;

        //Input saved as ints because it is easier than strings
        int hoursInput = 0;
        boolean valid = false;

        //Keep trying until valid input, bounds ensure reasonable time for each day
        while (!valid) {
            try {
                hoursInput = Integer.parseInt(IO.readln("Enter desired hours as an integer value between 8 and 15 (inclusive).\n"));

                if (hoursInput >= 8 && hoursInput <= 15) {
                    valid = true;
                    IO.println("Accepted: " + hoursInput + " hours.");
                }
            } catch (NumberFormatException e) {
                IO.println("Invalid, try again.");
            }
        }

        //Race weekend selection, save as boolean and save day as int for later
        valid = false;
        boolean race = false;
        int raceSelection = -1;
        int raceDay = -1;
        int raceLength = 0;

        while (!valid) {
            //Error handling
            try {
                raceSelection = Integer.parseInt(IO.readln("Race Weekend?\n 0 - No\n 1 - Yes\n"));

                if (raceSelection == 1) {
                    race = true;

                    //Another loop to make sure user correctly selects a day and length
                    boolean validDayLength = false;

                    //Error handling, keep trying until valid combo
                    while (!validDayLength) {
                        try {
                            raceDay = Integer.parseInt(IO.readln("Which day?\n 0 - Saturday\n 1 - Sunday\n"));

                            if (raceDay == 1 || raceDay == 0) {
                                raceLength = Integer.parseInt(IO.readln("How long?\n"));

                                if (raceLength > 0) {
                                    //Valid input, begin to exit loops
                                    validDayLength = true;
                                    IO.println("Race selection successful.");
                                } else {
                                    IO.println("Invalid, try again.");
                                }
                            } else {
                                IO.println("Invalid, try again.");
                            }
                        } catch (NumberFormatException e) {
                            IO.println("Invalid, try again.");
                        }
                    }

                    //Add time for warmup + cooldown
                    raceLength += 30;

                    //Set to exit loops
                    valid = true;

                } else if (raceSelection == 0) {
                    race = false;
                    valid = true;
                } else {
                    IO.println("Invalid, try again.");
                }

            } catch (NumberFormatException e) {
                IO.println("Invalid, try again.");
            }
        }

        //Assign time to days
        //total minutes remaining to be assigned, used for each day calculation
        int totalMinutes = hoursInput * 60;
        //desired minutes for the week, used later to ensure assigned times equal desired time
        int weekMinutes = totalMinutes;

        //Days stored as ints in array, easy for storage
        int[] days = new int[7];

        //Assign times based on day of race, update total time to account for race time
        if (race) {

            totalMinutes -= raceLength;
            Z5Time += raceLength;

            if (raceDay == 0) {
                days[5] = raceLength;
            } else {
                days[5] = (int) (totalMinutes * 0.2);
            }

            if (raceDay == 1) {
                days[6] = raceLength;
            } else {
                days[6] = (int) (totalMinutes * 0.1);
            }
        } else {
            days[5] = (int) (totalMinutes * 0.2);
            days[6] = (int) (totalMinutes * 0.1);
        }

        //Assign times to day based on proportion of remaining weekly time
        days[0] = (int) (totalMinutes * 0.11);
        days[1] = (int) (totalMinutes * 0.13);
        days[2] = (int) (totalMinutes * 0.22);
        days[3] = (int) (totalMinutes * 0.13);
        days[4] = (int) (totalMinutes * 0.11);

        //Select Workouts loop condition
        valid = false;

        //Set invalid by default to ensure input, workouts saved as ints
        int workoutOne = -1;
        int workoutTwo = -1;

        while (!valid) {
            //Error catching
            try {
                workoutOne = Integer.parseInt((IO.readln("Select first workout type:\n" +
                        "1 - Tempo\n" + "2 - Intervals (short)\n" + "3 - Intervals (long)\n" + "4 - Short Sprints\n")));

            } catch (NumberFormatException e) {
                IO.println("Invalid, try again.");
            }

            try {
                workoutTwo = Integer.parseInt((IO.readln("Select second workout type:\n" +
                        "1 - Tempo\n" + "2 - Intervals (short)\n" + "3 - Intervals (long)\n" + "4 - Short Sprints\n")));
            } catch (NumberFormatException e) {
                IO.println("Invalid, try again.");
            }

            //Only leave when both workouts are valid choices
            if ((workoutOne > 0 && workoutOne < 5) && (workoutTwo > 0 && workoutTwo < 5)) {

                IO.println("Workouts chosen successfully.");

                valid = true;

            } else {
                IO.println("Invalid, try again.");
            }
        }

        //Meet minimum time, add to Z2 days, avoid adding to race days (if applicable)
        int weekSum = 0;

        //Get actual times from days
        for (int i = 0; i < days.length; i++) {
            weekSum += days[i];
        }

        //Add required time to Z2 days to meet desired time
        if (weekSum < weekMinutes) {
            while (weekSum < weekMinutes) {

                //add to long ride day when under desired time by 5 minutes or less
                if (weekMinutes - weekSum <= 5) {
                    days[2] += weekMinutes - weekSum;
                    weekSum += weekMinutes - weekSum;
                    break;
                }

                for (int i = 0; i < days.length; i++) {
                    if (i == 0 || i == 2 || i == 4 || i == 6) {

                        //Skip race day when adding time
                        if (race && raceDay == 1 && i == 6) {
                            continue;
                        }

                        days[i] += 1;
                        weekSum += 1;

                        if (weekSum >= weekMinutes) {
                            break;
                        }
                    }
                }
            }
        }

        //Day 1
        IO.println();
        IO.println("Day 1:\n" + days[0] + " minutes Z2");

        // Workout One
        if (workoutOne == 1) {

            //Assign each proportion of time
            int block = (int) (days[1] * 0.5);
            int warmup = (int) (days[1] * 0.25);
            int cooldown = (int) (days[1] * 0.25);

            //Make divisible by five for tempo block
            while (block % 5 != 0) {
                block += 1;
            }

            //Assign variables for minimum loops
            int targetTime = days[1];
            int actualTime = block + warmup + cooldown;

            //Make actual time equal to desired, same logic is reused for every workout type
            //add time to meet target
            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = block + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = block + warmup + cooldown;
                }
            }

            //remove time to meet target
            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = block + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = block + warmup + cooldown;
                }
            }

            //Keep updating Z5 time according to workout type for stat summary
            Z5Time += block;

            //Output in required workout format
            IO.println();
            IO.println("Day 2:\n" + warmup + " minutes Z2 Warmup\n" +
                    block + " minutes tempo effort Z3/Z4\n" + cooldown + " minutes Z2 Cooldown");
        }

        if (workoutOne == 2) {

            int blockMinutes = (int) (days[1] * 0.4);
            int warmup = (int) (days[1] * 0.3);
            int cooldown = (int) (days[1] * 0.3);

            //Make divisible by 2 for intervals
            while (blockMinutes % 2 != 0) {
                blockMinutes += 1;
                warmup -= 1;
            }

            //Calculate number of intervals for output formatting
            int intervalCount = blockMinutes / 2;

            //Ensure calculated time equals target time
            int targetTime = days[1];
            int actualTime = blockMinutes + warmup + cooldown;

            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            //Only count ON time
            Z5Time += intervalCount;

            IO.println();
            IO.println("Day 2:\n" + warmup + " minutes Z2 warmup\n" +
                    intervalCount + " x minute on / minute off intervals\n" + cooldown + " minutes Z2 cooldown");
        }

        if (workoutOne == 3) {

            int blockMinutes = (int) (days[1] * 0.5);
            int warmup = (int) (days[1] * 0.25);
            int cooldown = (int) (days[1] * 0.25);

            //make divisible by 7 for intervals
            while (blockMinutes % 7 != 0) {
                blockMinutes += 1;
                warmup -= 1;
            }

            int intervalCount = blockMinutes / 7;

            int targetTime = days[1];
            int actualTime = blockMinutes + warmup + cooldown;

            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            Z5Time += intervalCount * 5;

            IO.println();
            IO.println("Day 2:\n" + warmup + " minutes Z2 warmup\n" +
                    intervalCount + " x 5 minutes on / 2 minutes off\n" + cooldown + " minutes Z2 cooldown");
        }

        if (workoutOne == 4) {

            int blockMinutes = (int) (days[1] * 0.4);

            //split warmup and cooldown later to avoid drastic difference (each rep is 12 minutes)
            int warmCoolPool = (int) (days[1] * 0.6);

            while (blockMinutes % 12 != 0) {
                blockMinutes += 1;
                warmCoolPool -= 1;
            }

            int intervalCount = blockMinutes / 12;
            int warmup = warmCoolPool / 2;
            int cooldown = warmCoolPool / 2;

            int targetTime = days[1];
            int actualTime = blockMinutes + warmup + cooldown;

            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            //Extra 3 seconds per interval for simpler conversion (sec -> min) math (assumed ramp up period)
            Z5Time += (intervalCount * 10 * 18) / 60;

            IO.println();
            IO.println("Day 2:\n" + warmup + " minutes Z2 warmup\n" +
                    intervalCount + " sets 10 x 15 second SS / 105 second rest, 2 minute rest between sets\n" +
                    cooldown + " minutes Z2 cooldown");
        }


        //Day 3, LR
        IO.println();
        IO.println("Day 3:\n" + days[2] + " minutes Z2");


        //Workout Two
        //Uses same logic as workout one
        if (workoutTwo == 1) {

            int block = (int) (days[3] * 0.5);
            int warmup = (int) (days[3] * 0.25);
            int cooldown = (int) (days[3] * 0.25);

            while (block % 5 != 0) {
                block += 1;
            }

            int targetTime = days[3];
            int actualTime = block + warmup + cooldown;

            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = block + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = block + warmup + cooldown;
                }
            }

            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = block + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = block + warmup + cooldown;
                }
            }

            Z5Time += block;

            IO.println();
            IO.println("Day 4:\n" + warmup + " minutes Z2 Warmup\n" +
                    block + " minutes tempo effort Z3/Z4\n" + cooldown + " minutes Z2 Cooldown");
        }

        if (workoutTwo == 2) {

            int blockMinutes = (int) (days[3] * 0.4);
            int warmup = (int) (days[3] * 0.3);
            int cooldown = (int) (days[3] * 0.3);

            while (blockMinutes % 2 != 0) {
                blockMinutes += 1;
                warmup -= 1;
            }

            int intervalCount = blockMinutes / 2;

            int targetTime = days[3];
            int actualTime = blockMinutes + warmup + cooldown;

            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            Z5Time += intervalCount;

            IO.println();
            IO.println("Day 4:\n" + warmup + " minutes Z2 warmup\n" +
                    intervalCount + " x minute on / minute off intervals\n" + cooldown + " minutes Z2 cooldown");
        }

        if (workoutTwo == 3) {

            int blockMinutes = (int) (days[3] * 0.5);
            int warmup = (int) (days[3] * 0.25);
            int cooldown = (int) (days[3] * 0.25);

            while (blockMinutes % 7 != 0) {
                blockMinutes += 1;
                warmup -= 1;
            }

            int intervalCount = blockMinutes / 7;

            int targetTime = days[3];
            int actualTime = blockMinutes + warmup + cooldown;

            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            Z5Time += intervalCount * 5;

            IO.println();
            IO.println("Day 4:\n" + warmup + " minutes Z2 warmup\n" +
                    intervalCount + " x 5 minutes on / 2 minutes off\n" + cooldown + " minutes Z2 cooldown");
        }

        if (workoutTwo == 4) {

            int blockMinutes = (int) (days[3] * 0.4);
            int warmCoolPool = (int) (days[3] * 0.6);

            while (blockMinutes % 12 != 0) {
                blockMinutes += 1;
                warmCoolPool -= 1;
            }

            int intervalCount = blockMinutes / 12;
            int warmup = warmCoolPool / 2;
            int cooldown = warmCoolPool / 2;

            int targetTime = days[3];
            int actualTime = blockMinutes + warmup + cooldown;

            while (targetTime > actualTime) {
                if (targetTime - actualTime > 1) {
                    warmup += 1;
                    cooldown += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup += 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            while (targetTime < actualTime) {
                if (actualTime - targetTime > 1) {
                    warmup -= 1;
                    cooldown -=1;
                    actualTime = blockMinutes + warmup + cooldown;
                } else {
                    warmup -= 1;
                    actualTime = blockMinutes + warmup + cooldown;
                }
            }

            Z5Time += (intervalCount * 10 * 18) / 60;

            IO.println();
            IO.println("Day 4:\n" + warmup + " minutes Z2 warmup\n" +
                    intervalCount + " sets 10 x 15 second SS / 105 second rest, 2 minute rest between sets\n" +
                    cooldown + " minutes Z2 cooldown");
        }

        //Day 5
        IO.println();
        IO.println("Day 5:\n" + days[4] + " minutes Z2");

        //Day 6, check for race day
        if (race && raceDay == 0) {
            IO.println();
            IO.println("Day 6:\n" + "15 minute warmup\n" + "Race (" + (raceLength - 30) +
                    " minutes)\n" + "15 minute cooldown\n");
        } else {
            IO.println();
            IO.println("Day 6:\n" + days[5] + " minutes Z2");
        }


        //Day 7, check for race day
        if (race && raceDay == 1) {
            IO.println();
            IO.println("Day 7:\n" + "15 minute warmup\n" + "Race (" + (raceLength - 30) +
                    " minutes)\n" + "15 minute cooldown\n");
        } else {
            IO.println();
            IO.println("Day 7:\n" + days[6] + " minutes Z2");
        }

        //Stat summary output
        IO.println();
        IO.println("Stat Summary:");
        IO.println("Week total minutes: " + weekSum);
        IO.println("Minutes above Z2: " + Z5Time);

        //Find percentage of time above Z2
        //0.0 added to Z5Time for double division
        double Z5proportion = ((Z5Time + 0.0) / weekSum) * 100;
        IO.println("Percentage above Z2: " + String.format("%.2f", Z5proportion) + "%");

    }
}

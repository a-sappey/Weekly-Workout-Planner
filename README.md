# Project Name

Weekly Workout Planner.

## The Problem

Prompts user for weekly total hours and preferred workout types to construct a weekly plan. 
Supports race weekend selection and provides detailed statistics summary output.

## How It Works

- Greets user
- Prompts for hours
- Prompts for race weekend selection
- Prompts for workout types
- Reads user input and constructs workout plan based on user's choices
- Outputs completed plan
- Outputs stat summary calculated from plan

![System diagram](SystemDiagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Java.io (included with Java 25)
- **External tools:** N/A

## Setup

Step-by-step:

> [!Warning]
> Only tested to work on Linux, setup instructions are for Ubuntu/Debian.

> [!NOTE]
> Requires Java 25 or newer to run, If installed Java version is older than Java 25, follow install instructions.

Install Java 25 if not already installed.
To check if correct version of java is installed:
```bash
java -version
```

If java is not installed or incorrect version:
```bash
sudo apt update
sudo apt install -y openjdk-25-jdk
```

Once Java is confirmed installed, confirm git is installed:
```bash
git --version
```
If a version number is returned, Git is installed, if "command not found is returned", run:
```bash
sudo apt update
sudo apt install git
```

Once git is confirmed installed:
```bash
git clone https://github.com/a-sappey/Weekly-Workout-Planner
cd Weekly-Workout-Planner/src
java Main.java
```
Program walkthrough is found in the "Usage" section.

## Usage:

In a fresh terminal, switch to the project directory:
```bash
cd Weekly-Workout-Planner/src
```
Then start program:
```bash
java Main.java
```

The first prompt will ask for the desired hours:
```bash
Enter desired hours as an integer value between 8 and 15 (inclusive).
12
```

The program will then ask if it is a race weekend:
```bash
Race Weekend?
0 - No
1 - Yes
0
```

If it is a race weekend, enter the corresponding value and 
follow the next prompts which will ask you for the day and length of the race.
In this demo, it is not a race weekend. Next the program will ask you to pick the first workout type:
```bash
Select first workout type:
1 - Tempo
2 - Intervals (short)
3 - Intervals (long)
4 - Short Sprints
1
Select second workout type:
1 - Tempo
2 - Intervals (short)
3 - Intervals (long)
4 - Short Sprints
3
```

Enter the value corresponding to the desired selection. 
The program will ask the same question to select the second workout type.

The program will now output the created workout plan, and a statistics summary.
The inputs from this example result in this output:
```bash
Day 1:
79 minutes Z2
Day 2:
21 minutes Z2 Warmup
50 minutes tempo effort Z3/Z4
22 minutes Z2 Cooldown
Day 3:
160 minutes Z2
Day 4:
21 minutes Z2 warmup
7 x 5 minutes on / 2 minutes off
23 minutes Z2 cooldown
Day 5:
79 minutes Z2
Day 6:
144 minutes Z2
Day 7:
72 minutes Z2
Stat Summary:
Week total minutes: 720
Minutes above Z2: 85
Percentage above Z2: 11.81%
```

## Roadmap

- [x] Basic calculation logic
- [x] Basic plan creation and output logic
- [x] Workout type selection support
- [x] Race weekend support
- [x] Stat summaries (Scheduled feature)
- [ ] Storage and retrieval function
- [ ] More schedule types ( <7 days/week)
- [ ] Season planner

## Demo

Video Link: https://youtu.be/GJm_WbFBdtM

## Author

Alex Sappey, https://github.com/a-sappey.
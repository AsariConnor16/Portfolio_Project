# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## [2026.12.6]

- Wrote README file in root directory of repository

## [2026.12.6]

- Answered reflection questions in component-finishing-touches file

## [2026.12.05]

- Finished writing test cases for ElevatorKernel
- Edited correspondence to include descriptions of the meanings of each internal variable
- Fixed a minor bug in findNextCommandUp and findNextCommandDown

## [2026.12.04]

- Edited convention and correspondence to include all new internal variables
- Edited diagnostics to display response time diagnostics more understandably

## [2026.12.03]
- Replaced findNextButton and findNextRequest methods with findNextCommand methods

## [2026.12.03]

- Simplified findNextFloorArcher so it simply calls findNextFloor if there are
 any active buttons or requests
- Removed recursive call from findNextFloor (it's dead code and will never execute)
- Edited Diagnostics.java to report summary statistics on the elevator's effiency

## [2026.12.02]
- Fixed bugs in findNextFloor, findNextRequestUp, findNextRequestDown
- Changed findNextFloorArcher implementation to match that of findNextFloor
  (other than the obvious difference)
- Edited diagnostics file to improve readability for the user

## [2026.11.26]

- Changed findNextFloor implementation to find the closest floor in the
  current direction (rather than the farthest)

## [2026.11.23]

- Added internal variable Sequence<Integer> responseTimes to model the time
  it takes the elevator to 'respond' to a button press/request
- Edited interfaces and classes to reflect the addition of the new internal
  variable

## [2026.11.20]

- Added alternate implementations for findNextFloor and goToFloor in Elevator.java
  and ElevatorSecondary.java
- Added internal variable floorsTravelled to Elevator.
- Added getFloorsTravelled and incrementFloorsTravelled to Kernel
- Created Diagnostics.java file to compare the efficiencies of the different
  implementations

## [2026.11.20]

- Edited findNextFloor so it handles the case where both buttonsPressed and
  requests are empty

## [2026.11.17]
 - Created main method that allows interactive use of the Elevator component
 - Added descriptive comments to main method

## [2026.11.17]

- Added internal variable topFloor used to track the top floor the elevator can
  reach
- Added a constructor so user can specify a top floor (it was originally hard-coded
  as 10)
- Edited all interfaces and classes to reflect the change

## [2026.11.17]

- Removed null checks from convention
- Edited transferFrom so that it directly looks at internal variables rather
  than calling Kernel methods to accomplish the same task
- Renamed ElevatorAbstractClass to ElevatorSecondary to follow OSU naming conventions

## [2026.11.13]

- Wrote test cases for ElevatorKernel
- Wrote test cases for Elevator

## [2026.11.13]

- Wrote convention and correspondence
- Implemented Kernel methods
- Implemented createNewRep and clear

## [2026.11.11]

- Completed ElevatorAbstractClass
- Edited ElevatorKernel interface
- Edited Elevator interface

## [2026.11.11]

- Completed ElevatorKernel interface
- Complete Elevator interface

## [2026.11.11]

- Completed proof of concept assignment
- Implemented some (but not all) Kernel and Secondary methods in the Elevator.MVP
  java file

## [2026.11.11]

- Completed component brainstorming assignment

## [Unreleased]

- Fixed an issue where the course URLs dropped the `web-sw1` paths

## [2026.07.06]

### Added

- Added an AGENTS.md file
- Added simplified DIRECTIONS.md file

### Removed

- Removed TODO tree extension and replaced with fork

## [2026.01.07]

### Fixed

- Fixed broken links

### Removed

- Disabled AI features globally

## [2025.08.21]

### Removed

- Disabled an aspect of the coderunner extension

## [2024.12.30]

### Added

- Added table-based rubrics to all 6 parts of the project

### Updated

- Updated gitignore to exclude more files

### Fixed

- Fixed image markdown in the interfaces document

## [2024.08.07]

### Added

- Added `/bin` to `.gitignore`, so binaries are no longer committed
- Added the TODO tree extensions to `extensions.json`
- Added the `todo-tree.general.showActivityBarBadge` setting to `settings.json`
- Added the `todo-tree.tree.showCountsInTree` setting to `settings.json`
- Added the VSCode PDF extension to `extensions.json`
- Added `java.debug.settings.vmArgs` setting to enable assertions (i.e., `-ea`)
- Added information about making branches to all parts of the project
- Added information about how to update the CHANGELOG to every part of the
  project
- Added information about how to make a pull request to every part of the
  project

### Changed

- Updated `settings.json` to format document on save using `editor.formatOnSave`
  setting
- Updated `settings.json` to exclude certain files from markdown to PDF
  generation using `markdown-pdf.convertOnSaveExclude` setting
- Updated `settings.json` to use latest `java.cleanup.actions` setting
- Updated `settings.json` to automatically choose line endings using `files.eol`
  setting
- Updated `settings.json` to organize imports automatically on save using the
  `editor.codeActionsOnSave` and `source.organizeImports` settings
- Changed the component brainstorming assignment to ask a few clarifying
  questions
- Changed the component brainstorming example from `Point3D` to `NaturalNumber`
  to avoid the getter/setter trend
- Updated assignment feedback sections to include a link to a survey that
  I'll actually review
- Updated README to include step about using template repo
- Updated part 3 rubric to include a hierarchy diagram
- Updated part 6 rubric to account for overall polish

### Fixed

- Fixed issue where checkstyle paths would not work on MacOS

### Removed

- Removed `java.saveActions.organizeImports` setting from `settings.json`
- Removed references to `Point3D` completely

## [2024.01.07]

### Added

- Added a list of extensions to capture the ideal student experience
- Added PDFs to the `.gitignore`
- Added the OSU checkstyle config file
- Added the OSU formatter config file
- Added a `settings.json` file to customize the student experience
- Created a README at the root to explain how to use the template repo
- Created initial drafts of the six portfolio assessments
- Added READMEs to key folders like `test` and `lib` to explain their purpose

[unreleased]: https://github.com/jrg94/portfolio-project/compare/v2026.07.06...HEAD
[2026.07.06]: https://github.com/jrg94/portfolio-project/compare/v2026.01.07...v2026.07.06
[2026.01.07]: https://github.com/jrg94/portfolio-project/compare/v2025.08.21...v2026.01.07
[2025.08.21]: https://github.com/jrg94/portfolio-project/compare/v2024.12.30...v2025.08.21
[2024.12.30]: https://github.com/jrg94/portfolio-project/compare/v2024.08.07...v2024.12.30
[2024.08.07]: https://github.com/jrg94/portfolio-project/compare/v2024.01.07...v2024.08.07
[2024.01.07]: https://github.com/jrg94/portfolio-project/releases/tag/v2024.01.07

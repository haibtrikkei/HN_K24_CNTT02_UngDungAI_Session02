# Unit Tests Documentation

Comprehensive unit tests for all 4 exercises (BaiTap1, BaiTap2, BaiTap3, BaiTap4).

## Test Files

### BaiTap1Test (`src/test/java/baitap_1/BaiTap1Test.java`)
Tests for product price management system using List and Set.

**Test Cases:**
- `testCalculateSum()` - Verify correct sum calculation of all prices
- `testCalculateAverage()` - Verify correct average price calculation
- `testCountGreaterThan1Million()` - Verify count of prices > 1,000,000
- `testCountLessThan100k()` - Verify count of prices < 100,000
- `testRemoveDuplicatesWithSet()` - Verify Set correctly removes duplicates
- `testEmptyPriceList()` - Verify handling of empty list
- `testSinglePrice()` - Verify handling of single price
- `testAllPricesGreaterThan1Million()` - Verify all prices above threshold
- `testNoPricesGreaterThan1Million()` - Verify no prices above threshold
- `testBoundaryPrice()` - Verify boundary condition handling

**Total: 10 tests**

### BaiTap2Test (`src/test/java/baitap_2/BaiTap2Test.java`)
Tests for email validation using Map and Regex.

**Test Cases:**
- `testValidEmail1/2/3/4()` - Verify valid email formats accepted
- `testValidEmailWithPlus()` - Verify emails with + character
- `testValidEmailWithDot()` - Verify emails with . in username
- `testInvalidEmailDoubleAt()` - Reject double @ symbol
- `testInvalidEmailNoAtSign()` - Reject missing @
- `testInvalidEmailNoDomain()` - Reject missing domain extension
- `testInvalidEmailEmpty()` - Reject empty string
- `testInvalidEmailOnlySpaces()` - Reject whitespace only
- `testInvalidEmailLeadingSpace()` - Reject leading space
- `testInvalidEmailTrailingSpace()` - Reject trailing space
- `testInvalidEmailInternalSpace()` - Reject internal spaces
- `testInvalidEmailNull()` - Reject null input
- `testInvalidEmailMissingTld()` - Reject missing TLD
- `testInvalidEmailSpecialChars()` - Reject invalid special characters
- `testEmailTokenizing()` - Verify tokenization by semicolon
- `testCountDelimiters()` - Verify delimiter counting
- `testEmptyString()` - Verify empty string handling

**Total: 21 tests**

### BaiTap3Test (`src/test/java/baitap_3/BaiTap3Test.java`)
Tests for prime number generation algorithm.

**Test Cases:**
- `testIsPrimeBasic()` - Verify basic prime numbers (2, 3, 5, 7)
- `testIsPrimeNotPrime()` - Verify rejection of non-primes
- `testIsPrimeLarge()` - Verify large primes (97, 101, 997)
- `testIsPrimeNotPrimeLarge()` - Verify large non-primes
- `testPrimesUpTo10()` - Verify first 4 primes
- `testPrimesUpTo20()` - Verify first 8 primes
- `testPrimesUpTo100()` - Verify 25 primes up to 100
- `testPrimesUpTo1()` - Verify no primes less than 2
- `testPrimesUpTo2()` - Verify only 2 as first prime
- `testPrimesAreInOrder()` - Verify primes in ascending order
- `testNoPrimesDuplicate()` - Verify no duplicates in result
- `testSpecificPrimes()` - Verify exact list of first 10 primes
- `testPrimeLimitBoundary()` - Verify boundary handling around 100
- `testTwoPrimes()` - Verify 2 and 3 are prime, 4 is not

**Total: 14 tests**

### BaiTap4Test (`src/test/java/baitap_4/BaiTap4Test.java`)
Tests for name normalization function.

**Test Cases:**
- `testNormalizeBasicName()` - Verify basic name normalization
- `testNormalizeNameWithExtraSpaces()` - Verify removal of extra spaces
- `testNormalizeNameWithLeadingSpaces()` - Verify trimming leading spaces
- `testNormalizeNameWithTrailingSpaces()` - Verify trimming trailing spaces
- `testNormalizeNameAllCaps()` - Verify conversion from all caps
- `testNormalizeNameAllLowercase()` - Verify conversion from all lowercase
- `testNormalizeNameMixed()` - Verify mixed case normalization
- `testNormalizeEmptyString()` - Verify handling of empty string
- `testNormalizeOnlySpaces()` - Verify handling of whitespace only
- `testNormalizeNull()` - Verify null input handling
- `testNormalizeSingleWord()` - Verify single word normalization
- `testNormalizeSingleWordWithSpaces()` - Verify single word with spaces
- `testNormalizeWithNumbers()` - Verify names with numbers
- `testNormalizeWithSpecialCharacters()` - Verify names with special chars
- `testNormalizeLongName()` - Verify long name normalization
- `testNormalizeMultipleConsecutiveSpaces()` - Verify space consolidation
- `testNormalizePreservesAccents()` - Verify Vietnamese character preservation
- `testNormalizeCapitalization()` - Verify proper capitalization
- `testNormalizeNoDoubleSpaces()` - Verify no double spaces in output

**Total: 19 tests**

## Running Tests

### Run All Tests
```bash
.\gradlew test
```

### Run Specific Test Class
```bash
.\gradlew test --tests baitap_1.BaiTap1Test
.\gradlew test --tests baitap_2.BaiTap2Test
.\gradlew test --tests baitap_3.BaiTap3Test
.\gradlew test --tests baitap_4.BaiTap4Test
```

### Run Specific Test Method
```bash
.\gradlew test --tests baitap_1.BaiTap1Test.testCalculateSum
```

## Test Report

After running tests, view the HTML report at:
```
build/reports/tests/test/index.html
```

## Summary

- **Total Test Cases:** 64 tests across 4 test classes
- **Framework:** JUnit 5 (Jupiter)
- **Coverage:**
  - BaiTap1: List operations, summation, averaging, counting, Set deduplication
  - BaiTap2: Email validation with Regex, StringTokenizer, Map storage
  - BaiTap3: Prime number algorithm with comprehensive boundary testing
  - BaiTap4: String normalization with trimming and capitalization

All tests pass successfully with Gradle build system.


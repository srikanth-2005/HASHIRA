Input Reading:

Reads multiple lines of input until the user types END.

Combines all lines into a single string for processing.

Extracting n and k:

Searches the input string for "n" and "k".

Converts these values from text to integers.

Parsing Roots:

Looks for all objects containing "base" and "value".

Converts each value string into a BigInteger using its specified base.

Stores all converted roots in a list.

Output:

Prints the first root from the list as a BigInteger.

Error Handling:

If anything goes wrong (missing values, invalid format), the program prints the standard Java error stack trace.

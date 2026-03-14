//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }


}

public int romanToInt(String s){
    int result = 0;
    for(int i = 0; i < s.length() ; i++){
        char currentChar = s.charAt(i);
        int currentValue = transformValue(currentChar);
        if(i + 1 < s.length()){
            int nextValue = transformValue(s.charAt(i + 1));
            if(currentValue < nextValue) result -= currentValue;
            else result += currentValue;
        }else{
            result += currentValue;
        }
    }
    return result;
}

public int transformValue(char c){
    return switch (c) {
        case 'I' -> 1;
        case 'V' -> 5;
        case 'X' -> 10;
        case 'L' -> 50;
        case 'C' -> 100;
        case 'D' -> 500;
        case 'M' -> 1000;
        default -> throw new IllegalArgumentException("Invalid character: " + c);
    };
}
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalTank = 0;
        int currentTank = 0;
        int startingStation = 0;

        for (int i = 0; i < gas.length; i++) {
            int netGas = gas[i] - cost[i];
            totalTank += netGas;
            currentTank += netGas;

            // If tank drops below 0, we cannot reach station i + 1 from startingStation
            if (currentTank < 0) {
                startingStation = i + 1; // Reset starting station to the next one
                currentTank = 0;         // Reset current tank
            }
        }

        // A valid circuit exists if and only if total gas >= total cost
        return (totalTank >= 0) ? startingStation : -1;
    }
}

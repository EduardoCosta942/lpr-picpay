public class Transferation {
    // Static Method to transfer
    public static boolean transfer(double value, Costumer[] costumers, String originator, String beneficiary){
        // Check if originator has the money for transferation
        for (int x = 0; x < costumers.length; x++){
            // Look for costumer
            if (costumers[x].getName().equals(originator)){
                // Check if costumer has the money
                if (costumers[x].getBalance() - value >= 0){
                    // Look for beneficiary
                    for (int y = 0; y < costumers.length; y++){
                        if (costumers[y].getName().equals(beneficiary)){
                            // Make transferation
                            costumers[x].setBalance(costumers[x].getBalance() - value);
                            costumers[y].setBalance(costumers[y].getBalance() + value);
                            return true;
                        }
                    }
                }


            }
        }
        return false;
    }
}

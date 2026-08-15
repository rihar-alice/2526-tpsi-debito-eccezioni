public class Main {
    public static void main(String[] args) {
        Distributore d = new Distributore();
        d.aggiungiProdotto(new Prodotto("Patatine", 1.50, 0));
        d.aggiungiProdotto(new Prodotto("Acqua", 1.00, 5));
        d.aggiungiProdotto(new Prodotto("Panino", 6.00, 2));
        d.inserisciCredito(1.50);

        try {
            d.acquista("Patatine");
        } catch (ProdottoEsauritoException e) {
            System.out.println(e.getMessage());
        } catch (CreditoInsufficienteException e) {
            System.out.println(e.getMessage());
        }

        try {
            d.acquista("Acqua");
        } catch (ProdottoEsauritoException e) {
            System.out.println(e.getMessage());
        } catch (CreditoInsufficienteException e) {
            System.out.println(e.getMessage());
        }

        try {
            d.acquista("Panino");
        } catch (ProdottoEsauritoException e) {
            System.out.println(e.getMessage());
        } catch (CreditoInsufficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}
import java.util.List;
import java.util.ArrayList;

public class Distributore {
    private List<Prodotto> catalogo;
    private double credito;

    public Distributore() {
        this.catalogo = new ArrayList<>();
        this.credito = 0;
    }

    public void aggiungiProdotto(Prodotto p) {
        this.catalogo.add(p);
    }

    public void inserisciCredito(double importo) {
        this.credito += importo;
    }

    public void acquista(String nomeProdotto) throws ProdottoEsauritoException, CreditoInsufficienteException {
        for (Prodotto p : this.catalogo) {
            if (p.getNome().equals(nomeProdotto)) {

                if (p.getQuantita() == 0) {
                    Prodotto alternativa = null;
                    for (Prodotto altro : this.catalogo) {
                        if (altro.getQuantita() > 0 && altro.getPrezzo() <= this.credito) {
                            alternativa = altro;
                        }
                    }
                    throw new ProdottoEsauritoException(nomeProdotto + " esaurito. Alternativa disponibile: " + alternativa.getNome());
                } else {
                    if (p.getPrezzo() > this.credito) {
                        throw new CreditoInsufficienteException("Credito insufficiente, mancano: " + (p.getPrezzo() - this.credito) + " euro.");
                    } else {
                        this.credito -= p.getPrezzo();
                        p.decrementaQuantita();
                    }
                }
            }
        }
    }
}
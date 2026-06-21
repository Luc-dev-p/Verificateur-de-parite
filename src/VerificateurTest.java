import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Test de la parité")
public class VerificateurTest {

    private Verificateur verif;

    @BeforeEach
     void preparer(){
        verif = new Verificateur();
    }
    @Test
    @DisplayName("3 est considéré impair")
    void troisEstPair(){
        boolean resultat =verif.estPair(3);
        assertFalse(resultat);
    }
    @Test
    @DisplayName("2 est considéré comme nombre pair")
    void deuxEstImpair(){
        boolean resultat =verif.estPair(2);
        assertTrue(resultat);
    }
    @Test
    @DisplayName("0 est considéré comme nombre pair")
    void zeroEstPair(){
        boolean resultat = verif.estPair(0);
        assertTrue(resultat);
    }
}

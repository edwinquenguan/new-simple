package org.example.questions;

import org.example.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class ElDashboard {
    public static Question<Visibility> esVisibleSuSaldo() {
        return Question.about("la visibilidad del saldo en el monedero")
                .answeredBy(actor -> Visibility.of(LoginPage.TEXTO_SALDO_MONEDERO).viewedBy(actor));
    }
}
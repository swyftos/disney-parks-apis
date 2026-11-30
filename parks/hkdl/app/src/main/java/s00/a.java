package s00;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class a extends r implements com.disney.wdpro.commons.adapter.c<C0070a, t00.b> {

    /* JADX INFO: renamed from: s00.a$a, reason: collision with other inner class name */
    class C0070a extends r.b {
        private String fractionFormat;
        private String integralFormat;
        private String integralFormatNegative;

        C0070a(ViewGroup viewGroup) {
            super(viewGroup);
            Context context = viewGroup.getContext();
            this.integralFormat = context.getString(rx.j.opp_dine_menu_price_integral_format);
            this.integralFormatNegative = context.getString(rx.j.opp_dine_menu_price_integral_format_negative);
            this.fractionFormat = context.getString(rx.j.opp_dine_menu_price_fraction_format);
            this.secondaryText.setVisibility(0);
        }

        protected void j(t00.b bVar) {
            super.g(bVar);
            yz.a aVarC = v00.h.c(bVar.g() ? bVar.e() : bVar.f());
            if (aVarC.f()) {
                TextView textView = this.primaryText;
                Locale locale = Locale.US;
                textView.setText(String.format(locale, this.integralFormatNegative, Integer.valueOf(aVarC.d())));
                this.secondaryText.setText(String.format(locale, this.fractionFormat, Integer.valueOf(aVarC.b())));
                return;
            }
            TextView textView2 = this.primaryText;
            Locale locale2 = Locale.US;
            textView2.setText(String.format(locale2, this.integralFormat, Integer.valueOf(aVarC.getDollars())));
            this.secondaryText.setText(String.format(locale2, this.fractionFormat, Integer.valueOf(aVarC.getCents())));
        }
    }

    public a() {
        super(null);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0070a c0070a, t00.b bVar) {
        c0070a.j(bVar);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0070a onCreateViewHolder(ViewGroup viewGroup) {
        return new C0070a(viewGroup);
    }
}

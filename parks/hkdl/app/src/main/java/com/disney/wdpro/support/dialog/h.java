package com.disney.wdpro.support.dialog;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.widget.TextView;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.google.common.collect.v0;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class h {
    private qm.j analyticsHelper;
    private a builder;

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.appcompat.app.c b() {
        this.analyticsHelper.e(AnalyticsConstants.ACTION_USER_ALERT, new Map.Entry[]{v0.k("alert.message", this.builder.message), v0.k("alert.title", this.builder.title)});
        androidx.appcompat.app.c cVarS = this.builder.alertBuilder.s();
        Typeface typefaceC = com.disney.wdpro.support.font.a.c(cVarS.getContext());
        cVarS.n(-2).setTypeface(typefaceC);
        cVarS.n(-1).setTypeface(typefaceC);
        cVarS.n(-3).setTypeface(typefaceC);
        Typeface typefaceE = com.disney.wdpro.support.font.a.e(cVarS.getContext());
        TextView textView = (TextView) cVarS.getWindow().findViewById(R.id.message);
        TextView textView2 = (TextView) cVarS.getWindow().findViewById(j70.g.alertTitle);
        textView.setTypeface(typefaceE);
        textView2.setTypeface(typefaceC);
        cVarS.setCanceledOnTouchOutside(this.builder.canceledOnTouchOutside);
        return cVarS;
    }

    private h(a aVar) {
        this.builder = aVar;
        this.analyticsHelper = aVar.alertBuilder.getContext().getApplicationContext().s().c();
    }

    public static class a {
        private androidx.appcompat.app.c.a alertBuilder;
        private boolean canceledOnTouchOutside = true;
        private String message;
        private String title;

        public a(Context context) {
            this.alertBuilder = new androidx.appcompat.app.c.a(context);
        }

        public a e(boolean z) {
            this.canceledOnTouchOutside = z;
            return this;
        }

        public a f(CharSequence charSequence) {
            this.alertBuilder.i(charSequence);
            this.message = charSequence.toString();
            return this;
        }

        public a g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.k(charSequence, onClickListener);
            return this;
        }

        public a h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.l(charSequence, onClickListener);
            return this;
        }

        public a i(int i, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.setPositiveButton(i, onClickListener);
            return this;
        }

        public a j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.p(charSequence, onClickListener);
            return this;
        }

        public a k(CharSequence charSequence) {
            this.alertBuilder.setTitle(charSequence);
            this.title = charSequence.toString();
            return this;
        }

        public androidx.appcompat.app.c l() {
            return new h(this).b();
        }

        public a(Context context, int i) {
            this.alertBuilder = new androidx.appcompat.app.c.a(context, i);
        }
    }
}

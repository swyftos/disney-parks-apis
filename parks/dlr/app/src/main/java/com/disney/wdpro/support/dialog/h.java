package com.disney.wdpro.support.dialog;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.common.collect.q1;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class h {
    private com.disney.wdpro.analytics.k analyticsHelper;
    private a builder;

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.appcompat.app.c b() {
        this.analyticsHelper.e("User Alert", new Map.Entry[]{q1.m("alert.message", this.builder.message), q1.m("alert.title", this.builder.title)});
        androidx.appcompat.app.c cVarR = this.builder.alertBuilder.r();
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(cVarR.getContext());
        cVarR.getButton(-2).setTypeface(typefaceD);
        cVarR.getButton(-1).setTypeface(typefaceD);
        cVarR.getButton(-3).setTypeface(typefaceD);
        Typeface typefaceG = com.disney.wdpro.support.font.a.g(cVarR.getContext());
        TextView textView = (TextView) cVarR.getWindow().findViewById(R.id.message);
        TextView textView2 = (TextView) cVarR.getWindow().findViewById(h70.g.alertTitle);
        textView.setTypeface(typefaceG);
        textView2.setTypeface(typefaceD);
        cVarR.setCanceledOnTouchOutside(this.builder.canceledOnTouchOutside);
        return cVarR;
    }

    private h(a aVar) {
        this.builder = aVar;
        this.analyticsHelper = aVar.alertBuilder.getContext().getApplicationContext().u().getAnalyticsHelper();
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
            this.alertBuilder.h(charSequence);
            this.message = charSequence.toString();
            return this;
        }

        public a g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.j(charSequence, onClickListener);
            return this;
        }

        public a h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.k(charSequence, onClickListener);
            return this;
        }

        public a i(int i, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.setPositiveButton(i, onClickListener);
            return this;
        }

        public a j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.alertBuilder.o(charSequence, onClickListener);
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

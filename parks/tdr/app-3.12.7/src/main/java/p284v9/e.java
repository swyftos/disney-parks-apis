package p284v9;

import android.content.Context;
import android.net.Uri;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TutorialPage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\tj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lv9/e;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)Ljava/lang/String;", "b", "Landroid/net/Uri;", "i", "()Landroid/net/Uri;", "a", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum e {
    TutorialPageOne { // from class: v9.e.b
        @Override // p284v9.e
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }

        @Override // p284v9.e
        public String g(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_tutorial_greeting_title);
            C4448t.e(string, "getString(...)");
            return string;
        }

        @Override // p284v9.e
        public Uri i() {
            Uri uri = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/tr01_greeting");
            C4448t.e(uri, "parse(...)");
            return uri;
        }
    },
    TutorialPageTwo { // from class: v9.e.d
        @Override // p284v9.e
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }

        @Override // p284v9.e
        public String g(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_tutorial_ticket_title);
            C4448t.e(string, "getString(...)");
            return string;
        }

        @Override // p284v9.e
        public Uri i() {
            Uri uri = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/tr02_ticket");
            C4448t.e(uri, "parse(...)");
            return uri;
        }
    },
    TutorialPageThree { // from class: v9.e.c
        @Override // p284v9.e
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }

        @Override // p284v9.e
        public String g(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_tutorial_onlinephoto_title);
            C4448t.e(string, "getString(...)");
            return string;
        }

        @Override // p284v9.e
        public Uri i() {
            Uri uri = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/tr03_onlinephoto");
            C4448t.e(uri, "parse(...)");
            return uri;
        }
    },
    TutorialPageFour { // from class: v9.e.a
        @Override // p284v9.e
        public String b(Context context) {
            C4448t.f(context, "context");
            return "";
        }

        @Override // p284v9.e
        public String g(Context context) {
            C4448t.f(context, "context");
            String string = context.getString(R$string.label_tutorial_login_title);
            C4448t.e(string, "getString(...)");
            return string;
        }

        @Override // p284v9.e
        public Uri i() {
            Uri uri = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/tr04_plan_login");
            C4448t.e(uri, "parse(...)");
            return uri;
        }
    };


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f57457f = Ea.b.a(a());

    /* synthetic */ e(C4440k c4440k) {
        this();
    }

    public abstract String b(Context context);

    public abstract String g(Context context);

    public abstract Uri i();
}

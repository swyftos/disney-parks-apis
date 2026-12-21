package jp.tokyodisneyresort.portalapp.ui.main.my;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OlcHorizontalMenuButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/B3;", "", "<init>", "()V", "", "a", "I", "c", "()I", "g", "(I)V", "iconImageResource", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "buttonText", "Lkotlin/Function0;", "Lza/G;", "LKa/a;", "d", "()LKa/a;", "h", "(LKa/a;)V", "onClick", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int iconImageResource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String buttonText = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onClick = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.A3
        @Override // Ka.a
        public final Object invoke() {
            return B3.e();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIconImageResource() {
        return this.iconImageResource;
    }

    public final Ka.a<p337za.G> d() {
        return this.onClick;
    }

    public final void f(String str) {
        C4448t.f(str, "<set-?>");
        this.buttonText = str;
    }

    public final void g(int i10) {
        this.iconImageResource = i10;
    }

    public final void h(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClick = aVar;
    }
}

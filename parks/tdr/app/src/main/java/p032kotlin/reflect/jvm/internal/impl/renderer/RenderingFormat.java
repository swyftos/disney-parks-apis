package p032kotlin.reflect.jvm.internal.impl.renderer;

import Ea.a;
import Ea.b;
import Ua.s;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public enum RenderingFormat {
    PLAIN { // from class: kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat.PLAIN
        @Override // p032kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        public String escape(String string) {
            C1346t.f(string, "string");
            return string;
        }
    },
    HTML { // from class: kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat.HTML
        @Override // p032kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        public String escape(String string) {
            C1346t.f(string, "string");
            return s.H(s.H(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    /* synthetic */ RenderingFormat(C1338k c1338k) {
        this();
    }

    public abstract String escape(String str);
}

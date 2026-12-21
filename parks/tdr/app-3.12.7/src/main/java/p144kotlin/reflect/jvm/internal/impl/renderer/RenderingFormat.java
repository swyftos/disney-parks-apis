package p144kotlin.reflect.jvm.internal.impl.renderer;

import Ea.a;
import Ea.b;
import Ua.s;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public enum RenderingFormat {
    PLAIN { // from class: kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat.PLAIN
        @Override // p144kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        public String escape(String string) {
            C4448t.f(string, "string");
            return string;
        }
    },
    HTML { // from class: kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat.HTML
        @Override // p144kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        public String escape(String string) {
            C4448t.f(string, "string");
            return s.H(s.H(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    /* synthetic */ RenderingFormat(C4440k c4440k) {
        this();
    }

    public abstract String escape(String str);
}

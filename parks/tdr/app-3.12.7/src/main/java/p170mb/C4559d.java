package p170mb;

import java.lang.annotation.Annotation;
import java.util.List;
import p104hb.b;
import p130jb.f;
import p130jb.m;
import p143kb.e;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: mb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lmb/d;", "Lhb/b;", "Lmb/c;", "<init>", "()V", "Lkb/f;", "encoder", "value", "Lza/G;", "c", "(Lkb/f;Lmb/c;)V", "Lkb/e;", "decoder", "b", "(Lkb/e;)Lmb/c;", "Ljb/f;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "a", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4559d implements b<C4558c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4559d f48018a = new C4559d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final f descriptor = a.f48020b;

    /* JADX INFO: renamed from: mb.d$a */
    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0019\u001a\u00020\u00068\u0016X\u0097D¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u001a8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0014\u0010$\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lmb/d$a;", "Ljb/f;", "<init>", "()V", "", "index", "", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "f", "(I)Ljava/util/List;", "g", "(I)Ljb/f;", "", "i", "(I)Z", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "getSerialName$annotations", "serialName", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "b", "()Z", "isNullable", "isInline", "d", "()I", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f48020b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final String serialName = "kotlinx.serialization.json.JsonArray";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ f f48022a = p117ib.a.h(p.f48040a).getDescriptor();

        private a() {
        }

        @Override // p130jb.f
        public boolean b() {
            return this.f48022a.b();
        }

        @Override // p130jb.f
        public int c(String name) {
            C4448t.f(name, "name");
            return this.f48022a.c(name);
        }

        @Override // p130jb.f
        /* JADX INFO: renamed from: d */
        public int getElementsCount() {
            return this.f48022a.getElementsCount();
        }

        @Override // p130jb.f
        public String e(int index) {
            return this.f48022a.e(index);
        }

        @Override // p130jb.f
        public List<Annotation> f(int index) {
            return this.f48022a.f(index);
        }

        @Override // p130jb.f
        public f g(int index) {
            return this.f48022a.g(index);
        }

        @Override // p130jb.f
        public List<Annotation> getAnnotations() {
            return this.f48022a.getAnnotations();
        }

        @Override // p130jb.f
        public m getKind() {
            return this.f48022a.getKind();
        }

        @Override // p130jb.f
        /* JADX INFO: renamed from: h */
        public String getSerialName() {
            return serialName;
        }

        @Override // p130jb.f
        public boolean i(int index) {
            return this.f48022a.i(index);
        }

        @Override // p130jb.f
        /* JADX INFO: renamed from: isInline */
        public boolean getIsInline() {
            return this.f48022a.getIsInline();
        }
    }

    private C4559d() {
    }

    @Override // p104hb.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4558c deserialize(e decoder) {
        C4448t.f(decoder, "decoder");
        q.g(decoder);
        return new C4558c((List) p117ib.a.h(p.f48040a).deserialize(decoder));
    }

    @Override // p104hb.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(p143kb.f encoder, C4558c value) {
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        q.h(encoder);
        p117ib.a.h(p.f48040a).serialize(encoder, value);
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public f getDescriptor() {
        return descriptor;
    }
}

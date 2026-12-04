package p038mb;

import java.lang.annotation.Annotation;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.f;
import p028jb.m;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: mb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lmb/d;", "Lhb/b;", "Lmb/c;", "<init>", "()V", "Lkb/f;", "encoder", "value", "Lza/G;", "c", "(Lkb/f;Lmb/c;)V", "Lkb/e;", "decoder", "b", "(Lkb/e;)Lmb/c;", "Ljb/f;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "a", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1417d implements b<C1416c> {
    public static final C1417d a = new C1417d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final f descriptor = a.b;

    /* JADX INFO: renamed from: mb.d$a */
    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0019\u001a\u00020\u00068\u0016X\u0097D¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u001a8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0014\u0010$\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lmb/d$a;", "Ljb/f;", "<init>", "()V", "", "index", "", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "f", "(I)Ljava/util/List;", "g", "(I)Ljb/f;", "", "i", "(I)Z", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "getSerialName$annotations", "serialName", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "b", "()Z", "isNullable", "isInline", "d", "()I", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class a implements f {
        public static final a b = new a();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final String serialName = "kotlinx.serialization.json.JsonArray";
        private final /* synthetic */ f a = p025ib.a.h(p.a).getDescriptor();

        private a() {
        }

        @Override // p028jb.f
        public boolean b() {
            return this.a.b();
        }

        @Override // p028jb.f
        public int c(String name) {
            C1346t.f(name, "name");
            return this.a.c(name);
        }

        @Override // p028jb.f
        /* JADX INFO: renamed from: d */
        public int getElementsCount() {
            return this.a.getElementsCount();
        }

        @Override // p028jb.f
        public String e(int index) {
            return this.a.e(index);
        }

        @Override // p028jb.f
        public List<Annotation> f(int index) {
            return this.a.f(index);
        }

        @Override // p028jb.f
        public f g(int index) {
            return this.a.g(index);
        }

        @Override // p028jb.f
        public List<Annotation> getAnnotations() {
            return this.a.getAnnotations();
        }

        @Override // p028jb.f
        public m getKind() {
            return this.a.getKind();
        }

        @Override // p028jb.f
        /* JADX INFO: renamed from: h */
        public String getSerialName() {
            return serialName;
        }

        @Override // p028jb.f
        public boolean i(int index) {
            return this.a.i(index);
        }

        @Override // p028jb.f
        /* JADX INFO: renamed from: isInline */
        public boolean getIsInline() {
            return this.a.getIsInline();
        }
    }

    private C1417d() {
    }

    @Override // p022hb.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1416c deserialize(e decoder) {
        C1346t.f(decoder, "decoder");
        q.g(decoder);
        return new C1416c((List) p025ib.a.h(p.a).deserialize(decoder));
    }

    @Override // p022hb.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(p031kb.f encoder, C1416c value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        q.h(encoder);
        p025ib.a.h(p.a).serialize(encoder, value);
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public f getDescriptor() {
        return descriptor;
    }
}

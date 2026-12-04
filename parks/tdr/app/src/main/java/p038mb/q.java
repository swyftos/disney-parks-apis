package p038mb;

import java.lang.annotation.Annotation;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p028jb.m;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p079za.k;
import p079za.l;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0012\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkb/f;", "encoder", "Lza/G;", "h", "(Lkb/f;)V", "Lkb/e;", "decoder", "g", "(Lkb/e;)V", "Lmb/g;", "d", "(Lkb/e;)Lmb/g;", "Lmb/r;", "e", "(Lkb/f;)Lmb/r;", "Lkotlin/Function0;", "Ljb/f;", "deferred", "f", "(LKa/a;)Ljb/f;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q {

    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"mb/q$a", "Ljb/f;", "", "index", "", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "f", "(I)Ljava/util/List;", "g", "(I)Ljb/f;", "", "i", "(I)Z", "a", "Lza/k;", "()Ljb/f;", "original", "h", "()Ljava/lang/String;", "serialName", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "d", "()I", "elementsCount", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k original;

        a(Ka.a<? extends f> aVar) {
            this.original = l.a(aVar);
        }

        private final f a() {
            return (f) this.original.getValue();
        }

        @Override // p028jb.f
        public int c(String name) {
            C1346t.f(name, "name");
            return a().c(name);
        }

        @Override // p028jb.f
        /* JADX INFO: renamed from: d */
        public int getElementsCount() {
            return a().getElementsCount();
        }

        @Override // p028jb.f
        public String e(int index) {
            return a().e(index);
        }

        @Override // p028jb.f
        public List<Annotation> f(int index) {
            return a().f(index);
        }

        @Override // p028jb.f
        public f g(int index) {
            return a().g(index);
        }

        @Override // p028jb.f
        public m getKind() {
            return a().getKind();
        }

        @Override // p028jb.f
        /* JADX INFO: renamed from: h */
        public String getSerialName() {
            return a().getSerialName();
        }

        @Override // p028jb.f
        public boolean i(int index) {
            return a().i(index);
        }
    }

    public static final g d(e eVar) {
        C1346t.f(eVar, "<this>");
        g gVar = eVar instanceof g ? (g) eVar : null;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + O.b(eVar.getClass()));
    }

    public static final r e(p031kb.f fVar) {
        C1346t.f(fVar, "<this>");
        r rVar = fVar instanceof r ? (r) fVar : null;
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + O.b(fVar.getClass()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f f(Ka.a<? extends f> aVar) {
        return new a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(e eVar) {
        d(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(p031kb.f fVar) {
        e(fVar);
    }
}

package p044ob;

import Ka.l;
import Qa.d;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.a;
import p022hb.j;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p032kotlin.jvm.internal.V;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001Bß\u0001\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012*\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u0012.\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u0002\u0012&\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u00122\u0010\u0010\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000e0\bj\u0006\u0012\u0002\b\u0003`\u000f0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\b\b\u0000\u0010\u0016*\u00020\u00152\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\"\b\b\u0000\u0010\u0016*\u00020\u00152\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0016*\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0010\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u001fH\u0016¢\u0006\u0004\b!\u0010\"R$\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R8\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010#R<\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R4\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R@\u0010\u0010\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000e0\bj\u0006\u0012\u0002\b\u0003`\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u001a\u0010\u0012\u001a\u00020\u00118\u0010X\u0090\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010(¨\u0006)"}, d2 = {"Lob/b;", "Lob/c;", "", "LQa/d;", "Lob/a;", "class2ContextualFactory", "Lhb/b;", "polyBase2Serializers", "Lkotlin/Function1;", "Lhb/j;", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "", "polyBase2NamedSerializers", "Lhb/a;", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "", "hasInterfaceContextualSerializers", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V", "", "T", "baseClass", "value", "e", "(LQa/d;Ljava/lang/Object;)Lhb/j;", "serializedClassName", "d", "(LQa/d;Ljava/lang/String;)Lhb/a;", "kClass", "", "typeArgumentsSerializers", "a", "(LQa/d;Ljava/util/List;)Lhb/b;", "Ljava/util/Map;", "b", "c", "f", "Z", "()Z", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map<d<?>, a> class2ContextualFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<d<?>, Map<d<?>, p022hb.b<?>>> polyBase2Serializers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map<d<?>, l<?, j<?>>> polyBase2DefaultSerializerProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map<d<?>, Map<String, p022hb.b<?>>> polyBase2NamedSerializers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map<d<?>, l<String, a<?>>> polyBase2DefaultDeserializerProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean hasInterfaceContextualSerializers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Map<d<?>, ? extends a> class2ContextualFactory, Map<d<?>, ? extends Map<d<?>, ? extends p022hb.b<?>>> polyBase2Serializers, Map<d<?>, ? extends l<?, ? extends j<?>>> polyBase2DefaultSerializerProvider, Map<d<?>, ? extends Map<String, ? extends p022hb.b<?>>> polyBase2NamedSerializers, Map<d<?>, ? extends l<? super String, ? extends a<?>>> polyBase2DefaultDeserializerProvider, boolean z) {
        super(null);
        C1346t.f(class2ContextualFactory, "class2ContextualFactory");
        C1346t.f(polyBase2Serializers, "polyBase2Serializers");
        C1346t.f(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        C1346t.f(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        C1346t.f(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.class2ContextualFactory = class2ContextualFactory;
        this.polyBase2Serializers = polyBase2Serializers;
        this.polyBase2DefaultSerializerProvider = polyBase2DefaultSerializerProvider;
        this.polyBase2NamedSerializers = polyBase2NamedSerializers;
        this.polyBase2DefaultDeserializerProvider = polyBase2DefaultDeserializerProvider;
        this.hasInterfaceContextualSerializers = z;
    }

    @Override // p044ob.c
    public <T> p022hb.b<T> a(d<T> kClass, List<? extends p022hb.b<?>> typeArgumentsSerializers) {
        C1346t.f(kClass, "kClass");
        C1346t.f(typeArgumentsSerializers, "typeArgumentsSerializers");
        a aVar = this.class2ContextualFactory.get(kClass);
        p022hb.b<T> bVar = aVar != null ? (p022hb.b<T>) aVar.a(typeArgumentsSerializers) : null;
        if (bVar != null) {
            return bVar;
        }
        return null;
    }

    @Override // p044ob.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getHasInterfaceContextualSerializers() {
        return this.hasInterfaceContextualSerializers;
    }

    @Override // p044ob.c
    public <T> a<T> d(d<? super T> baseClass, String serializedClassName) {
        C1346t.f(baseClass, "baseClass");
        Map<String, p022hb.b<?>> map = this.polyBase2NamedSerializers.get(baseClass);
        p022hb.b<?> bVar = map != null ? map.get(serializedClassName) : null;
        if (bVar == null) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        l<String, a<?>> lVar = this.polyBase2DefaultDeserializerProvider.get(baseClass);
        l<String, a<?>> lVar2 = V.m(lVar, 1) ? lVar : null;
        if (lVar2 != null) {
            return (a) lVar2.invoke(serializedClassName);
        }
        return null;
    }

    @Override // p044ob.c
    public <T> j<T> e(d<? super T> baseClass, T value) {
        C1346t.f(baseClass, "baseClass");
        C1346t.f(value, "value");
        if (!baseClass.isInstance(value)) {
            return null;
        }
        Map<d<?>, p022hb.b<?>> map = this.polyBase2Serializers.get(baseClass);
        p022hb.b<?> bVar = map != null ? map.get(O.b(value.getClass())) : null;
        if (bVar == null) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        l<?, j<?>> lVar = this.polyBase2DefaultSerializerProvider.get(baseClass);
        l<?, j<?>> lVar2 = V.m(lVar, 1) ? lVar : null;
        if (lVar2 != null) {
            return (j) lVar2.invoke(value);
        }
        return null;
    }
}

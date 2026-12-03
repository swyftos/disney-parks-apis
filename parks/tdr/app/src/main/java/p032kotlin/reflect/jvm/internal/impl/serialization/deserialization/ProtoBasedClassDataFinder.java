package p032kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import Ka.l;
import Pa.f;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import p032kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import p032kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: compiled from: ProtoBasedClassDataFinder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ProtoBasedClassDataFinder implements ClassDataFinder {
    private final Map<ClassId, ProtoBuf.Class> classIdToProto;
    private final l<ClassId, SourceElement> classSource;
    private final BinaryVersion metadataVersion;
    private final NameResolver nameResolver;

    /* JADX WARN: Multi-variable type inference failed */
    public ProtoBasedClassDataFinder(ProtoBuf.PackageFragment proto, NameResolver nameResolver, BinaryVersion metadataVersion, l<? super ClassId, ? extends SourceElement> classSource) {
        C1346t.f(proto, "proto");
        C1346t.f(nameResolver, "nameResolver");
        C1346t.f(metadataVersion, "metadataVersion");
        C1346t.f(classSource, "classSource");
        this.nameResolver = nameResolver;
        this.metadataVersion = metadataVersion;
        this.classSource = classSource;
        List<ProtoBuf.Class> class_List = proto.getClass_List();
        C1346t.e(class_List, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(f.c(M.d(C1321q.v(class_List, 10)), 16));
        for (Object obj : class_List) {
            linkedHashMap.put(NameResolverUtilKt.getClassId(this.nameResolver, ((ProtoBuf.Class) obj).getFqName()), obj);
        }
        this.classIdToProto = linkedHashMap;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    public ClassData findClassData(ClassId classId) {
        C1346t.f(classId, "classId");
        ProtoBuf.Class r0 = this.classIdToProto.get(classId);
        if (r0 == null) {
            return null;
        }
        return new ClassData(this.nameResolver, r0, this.metadataVersion, this.classSource.invoke(classId));
    }

    public final Collection<ClassId> getAllClassIds() {
        return this.classIdToProto.keySet();
    }
}

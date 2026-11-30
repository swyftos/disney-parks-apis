package kotlin.reflect.jvm.internal.impl.km;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmEnumEntryExtension;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.MetadataExtensions;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@SourceDebugExtension({"SMAP\nNodes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Nodes.kt\nkotlin/metadata/KmEnumEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,869:1\n1617#2,9:870\n1869#2:879\n1870#2:881\n1626#2:882\n1#3:880\n*S KotlinDebug\n*F\n+ 1 Nodes.kt\nkotlin/metadata/KmEnumEntry\n*L\n560#1:870,9\n560#1:879\n560#1:881\n560#1:882\n560#1:880\n*E\n"})
public final class KmEnumEntry {

    @NotNull
    private final List<KmAnnotation> annotations;

    @NotNull
    private final List<KmEnumEntryExtension> extensions;

    @NotNull
    private String name;

    public KmEnumEntry(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, PassesResourceConstants.AffiliationConstants.NAME);
        this.name = str;
        this.annotations = new ArrayList(0);
        List<MetadataExtensions> iNSTANCES$kotlin_metadata = MetadataExtensions.Companion.getINSTANCES$kotlin_metadata();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iNSTANCES$kotlin_metadata.iterator();
        while (it.hasNext()) {
            KmEnumEntryExtension kmEnumEntryExtensionCreateEnumEntryExtension = ((MetadataExtensions) it.next()).createEnumEntryExtension();
            if (kmEnumEntryExtensionCreateEnumEntryExtension != null) {
                arrayList.add(kmEnumEntryExtensionCreateEnumEntryExtension);
            }
        }
        this.extensions = arrayList;
    }

    @NotNull
    public final List<KmAnnotation> getAnnotations() {
        return this.annotations;
    }

    @NotNull
    public String toString() {
        return this.name;
    }
}

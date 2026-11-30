package rrdmyaixwdidvtq;

import android.content.Context;
import android.os.Build;
import com.inmobile.MMEConstants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import jq0.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper;", "", "Landroid/content/Context;", "appContext", "", "apiLevel", "", "", "permissions", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosures", "<init>", "(Landroid/content/Context;ILjava/util/Collection;Ljava/util/Collection;)V", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "checkRejection", "()Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "Lkotlin/Function0;", "resume", "ifPermitted", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "I", "apiLevelRejection", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "Landroid/content/Context;", "", "disclosureRejections", "Ljava/util/Map;", "Ljava/util/Collection;", "permissionRejections", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataProviderRequirementsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataProviderRequirementsHelper.kt\ncom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,48:1\n1855#2:49\n1856#2:57\n1855#2:58\n1856#2:66\n361#3,7:50\n361#3,7:59\n*S KotlinDebug\n*F\n+ 1 DataProviderRequirementsHelper.kt\ncom/inmobile/sse/datacollection/providers/DataProviderRequirementsHelper\n*L\n24#1:49\n24#1:57\n31#1:58\n31#1:66\n26#1:50,7\n36#1:59,7\n*E\n"})
public final class k {
    public static int h = 95;
    public static int i = 1;
    public static int j = 2;

    @NotNull
    private final Context a;
    private final int b;

    @Nullable
    private final Collection<String> c;

    @Nullable
    private final Collection<MMEConstants.DISCLOSURES> d;

    @NotNull
    private final c e;

    @NotNull
    private final Map<String, c> f;

    @NotNull
    private final Map<MMEConstants.DISCLOSURES, c> g;

    public k(@NotNull Context context, int i2, @Nullable Collection<String> collection, @Nullable Collection<? extends MMEConstants.DISCLOSURES> collection2) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.a = context;
        this.b = i2;
        this.c = collection;
        this.d = collection2;
        this.e = c.a.h();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
    }

    public static int b() {
        return 23;
    }

    @Nullable
    public final c a() {
        if (Build.VERSION.SDK_INT < this.b) {
            return this.e;
        }
        Collection<String> collection = this.c;
        if (collection != null) {
            for (String str : collection) {
                if (!z0.e(this.a, str)) {
                    Map<String, c> map = this.f;
                    c cVarG = map.get(str);
                    if (cVarG == null) {
                        c.a aVar = c.a;
                        int i2 = h;
                        if ((i2 * (i + i2)) % j != 0) {
                            h = 30;
                            i = 94;
                        }
                        cVarG = aVar.g(str);
                        map.put(str, cVarG);
                        int i3 = h;
                        if ((i3 * (i + i3)) % j != 0) {
                            h = b();
                            i = 1;
                        }
                    }
                    return cVarG;
                }
            }
        }
        Collection<MMEConstants.DISCLOSURES> collection2 = this.d;
        if (collection2 == null) {
            return null;
        }
        for (MMEConstants.DISCLOSURES disclosures : collection2) {
            Map<MMEConstants.DISCLOSURES, Boolean> mapA = C0068.g.a();
            if (mapA != null ? Intrinsics.areEqual(mapA.get(disclosures), Boolean.FALSE) : false) {
                Map<MMEConstants.DISCLOSURES, c> map2 = this.g;
                c cVarE = map2.get(disclosures);
                if (cVarE == null) {
                    cVarE = c.a.e(disclosures);
                    map2.put(disclosures, cVarE);
                }
                return cVarE;
            }
        }
        return null;
    }

    public /* synthetic */ k(Context context, int i2, Collection collection, Collection collection2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? 1 : i2, (i3 & 4) != 0 ? null : collection, (i3 & 8) != 0 ? null : collection2);
    }
}

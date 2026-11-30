package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkKey;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005:\u0004\u001f !\"B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00028\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0015\u001a\u00020\bH&¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\bH&¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkKey;", "K", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkConfig;", "C", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "deepLinkMapKey", "<init>", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)V", "", "mapOfDeepLinks", "", "init", "(Ljava/util/Map;)V", "config", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkConfig;)Lcom/disney/wdpro/aligator/NavigationEntry;", "key", "resolveKeyString", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkKey;", "uri", "createNavigationEntry", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkConfig;Ljava/lang/String;)Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/analytics/o;", "Ljava/lang/String;", "deepLinkMap", "Ljava/util/Map;", "MADeepLinkKey", "MADeepLinkConfig", "MAExternalDeepLinkMapNotFoundException", "MADeepLinkBindingNotFoundException", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExternalDeepLinkFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExternalDeepLinkFactory.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n136#2,9:274\n216#2:283\n217#2:285\n145#2:286\n1#3:284\n*S KotlinDebug\n*F\n+ 1 OrionExternalDeepLinkFactory.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory\n*L\n86#1:274,9\n86#1:283\n86#1:285\n86#1:286\n86#1:284\n*E\n"})
public abstract class MAExternalDeepLinkFactory<K extends MADeepLinkKey, C extends MADeepLinkConfig> {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;
    private Map<MADeepLinkKey, String> deepLinkMap;

    @NotNull
    private final String deepLinkMapKey;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkBindingNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "deepLinkMapKey", "", "deepLinkKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeepLinkMapKey", "()Ljava/lang/String;", "getDeepLinkKey", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class MADeepLinkBindingNotFoundException extends Exception {

        @NotNull
        private final String deepLinkKey;

        @NotNull
        private final String deepLinkMapKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MADeepLinkBindingNotFoundException(@NotNull String str, @NotNull String str2) {
            super(str2 + " was not found in the " + str);
            Intrinsics.checkNotNullParameter(str, "deepLinkMapKey");
            Intrinsics.checkNotNullParameter(str2, "deepLinkKey");
            this.deepLinkMapKey = str;
            this.deepLinkKey = str2;
        }

        public static /* synthetic */ MADeepLinkBindingNotFoundException copy$default(MADeepLinkBindingNotFoundException mADeepLinkBindingNotFoundException, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mADeepLinkBindingNotFoundException.deepLinkMapKey;
            }
            if ((i & 2) != 0) {
                str2 = mADeepLinkBindingNotFoundException.deepLinkKey;
            }
            return mADeepLinkBindingNotFoundException.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeepLinkMapKey() {
            return this.deepLinkMapKey;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeepLinkKey() {
            return this.deepLinkKey;
        }

        @NotNull
        public final MADeepLinkBindingNotFoundException copy(@NotNull String deepLinkMapKey, @NotNull String deepLinkKey) {
            Intrinsics.checkNotNullParameter(deepLinkMapKey, "deepLinkMapKey");
            Intrinsics.checkNotNullParameter(deepLinkKey, "deepLinkKey");
            return new MADeepLinkBindingNotFoundException(deepLinkMapKey, deepLinkKey);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MADeepLinkBindingNotFoundException)) {
                return false;
            }
            MADeepLinkBindingNotFoundException mADeepLinkBindingNotFoundException = (MADeepLinkBindingNotFoundException) other;
            return Intrinsics.areEqual(this.deepLinkMapKey, mADeepLinkBindingNotFoundException.deepLinkMapKey) && Intrinsics.areEqual(this.deepLinkKey, mADeepLinkBindingNotFoundException.deepLinkKey);
        }

        @NotNull
        public final String getDeepLinkKey() {
            return this.deepLinkKey;
        }

        @NotNull
        public final String getDeepLinkMapKey() {
            return this.deepLinkMapKey;
        }

        public int hashCode() {
            return (this.deepLinkMapKey.hashCode() * 31) + this.deepLinkKey.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "MADeepLinkBindingNotFoundException(deepLinkMapKey=" + this.deepLinkMapKey + ", deepLinkKey=" + this.deepLinkKey + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkConfig;", "", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkKey;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MADeepLinkConfig {
        @NotNull
        MADeepLinkKey getDeepLinkKey();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkKey;", "", "getKey", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MADeepLinkKey {
        @NotNull
        String getKey();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MAExternalDeepLinkMapNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "deepLinkMapKey", "", "<init>", "(Ljava/lang/String;)V", "getDeepLinkMapKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class MAExternalDeepLinkMapNotFoundException extends Exception {

        @NotNull
        private final String deepLinkMapKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAExternalDeepLinkMapNotFoundException(@NotNull String str) {
            super(str + " json object not found");
            Intrinsics.checkNotNullParameter(str, "deepLinkMapKey");
            this.deepLinkMapKey = str;
        }

        public static /* synthetic */ MAExternalDeepLinkMapNotFoundException copy$default(MAExternalDeepLinkMapNotFoundException mAExternalDeepLinkMapNotFoundException, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAExternalDeepLinkMapNotFoundException.deepLinkMapKey;
            }
            return mAExternalDeepLinkMapNotFoundException.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeepLinkMapKey() {
            return this.deepLinkMapKey;
        }

        @NotNull
        public final MAExternalDeepLinkMapNotFoundException copy(@NotNull String deepLinkMapKey) {
            Intrinsics.checkNotNullParameter(deepLinkMapKey, "deepLinkMapKey");
            return new MAExternalDeepLinkMapNotFoundException(deepLinkMapKey);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAExternalDeepLinkMapNotFoundException) && Intrinsics.areEqual(this.deepLinkMapKey, ((MAExternalDeepLinkMapNotFoundException) other).deepLinkMapKey);
        }

        @NotNull
        public final String getDeepLinkMapKey() {
            return this.deepLinkMapKey;
        }

        public int hashCode() {
            return this.deepLinkMapKey.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "MAExternalDeepLinkMapNotFoundException(deepLinkMapKey=" + this.deepLinkMapKey + ")";
        }
    }

    public MAExternalDeepLinkFactory(@NotNull o oVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(str, "deepLinkMapKey");
        this.crashHelper = oVar;
        this.deepLinkMapKey = str;
    }

    @Nullable
    public abstract NavigationEntry<?> createNavigationEntry(@NotNull C config, @NotNull String uri);

    @Nullable
    public final NavigationEntry<?> getNavigationEntry(@NotNull C config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Map<MADeepLinkKey, String> map = this.deepLinkMap;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deepLinkMap");
            map = null;
        }
        String str = map.get(config.getDeepLinkKey());
        if (str == null) {
            return null;
        }
        return createNavigationEntry(config, str);
    }

    public final void init(@NotNull Map<String, String> mapOfDeepLinks) {
        Pair pair;
        Intrinsics.checkNotNullParameter(mapOfDeepLinks, "mapOfDeepLinks");
        if (mapOfDeepLinks.isEmpty()) {
            this.crashHelper.recordHandledException(new MAExternalDeepLinkMapNotFoundException(this.deepLinkMapKey));
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : mapOfDeepLinks.entrySet()) {
            MADeepLinkKey mADeepLinkKeyResolveKeyString = resolveKeyString(entry.getKey());
            if (mADeepLinkKeyResolveKeyString == null) {
                this.crashHelper.recordHandledException(new MADeepLinkBindingNotFoundException(this.deepLinkMapKey, entry.getKey()));
                pair = null;
            } else {
                pair = TuplesKt.to(mADeepLinkKeyResolveKeyString, entry.getValue());
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        this.deepLinkMap = MapsKt.toMap(arrayList);
    }

    @Nullable
    public abstract K resolveKeyString(@NotNull String key);

    public /* synthetic */ MAExternalDeepLinkFactory(o oVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, (i & 2) != 0 ? "externalLinks" : str);
    }
}

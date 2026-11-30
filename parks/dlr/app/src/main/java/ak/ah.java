package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSessionReplayConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplayConfiguration.kt\ncom/contentsquare/android/internal/features/sessionreplay/config/SessionReplayConfiguration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1747#2,3:253\n1747#2,3:257\n1747#2,3:260\n1747#2,3:263\n1#3:256\n*S KotlinDebug\n*F\n+ 1 SessionReplayConfiguration.kt\ncom/contentsquare/android/internal/features/sessionreplay/config/SessionReplayConfiguration\n*L\n153#1:253,3\n220#1:257,3\n247#1:260,3\n249#1:263,3\n*E\n"})
public final class ah {

    @NotNull
    public final dj.d a;

    @NotNull
    public final zi.b b;

    @NotNull
    public final gj.d c;

    @Nullable
    public a d;

    @Nullable
    public b e;

    @Nullable
    public yh f;

    public static final class a {
        public final boolean a;
        public final int b;

        public a(int i, boolean z) {
            this.a = z;
            this.b = i;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public final int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return Integer.hashCode(this.b) + (r0 * 31);
        }

        @NotNull
        public final String toString() {
            return "RemoteForceMaskingCache(isRemoteForceMaskEnabled=" + this.a + ", hash=" + this.b + ')';
        }
    }

    public static final class b {
        public final boolean a;
        public final int b;

        public b(int i, boolean z) {
            this.a = z;
            this.b = i;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public final int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return Integer.hashCode(this.b) + (r0 * 31);
        }

        @NotNull
        public final String toString() {
            return "RemoteImageMaskingCache(isRemoteAllImagesMasked=" + this.a + ", hash=" + this.b + ')';
        }
    }

    public ah(@NotNull dj.d dVar, @NotNull zi.b bVar, @NotNull gj.d dVar2) {
        Intrinsics.checkNotNullParameter(dVar, "preferenceStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(dVar2, "buildInformation");
        this.a = dVar;
        this.b = bVar;
        this.c = dVar2;
    }

    public static Object b(List list, String str, Function1 function1, Function1 function2) {
        Object obj = null;
        for (Object obj2 : list) {
            if (((Boolean) function1.invoke(obj2)).booleanValue()) {
                List list2 = (List) function2.invoke(obj2);
                if (list2.contains("**")) {
                    obj = obj2;
                } else if (list2.isEmpty()) {
                    continue;
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (gj.y.a((String) it.next(), str)) {
                            return obj2;
                        }
                    }
                }
            }
        }
        return obj;
    }

    public final yh a() {
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.MaskingRules maskingRules;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        List<JsonConfig.MaskingRulesTextMasking> listD = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null || (maskingRules = sessionReplay.getMaskingRules()) == null) ? null : maskingRules.d();
        if (listD == null || listD.isEmpty()) {
            return null;
        }
        String strD = this.c.d();
        int iHashCode = listD.hashCode();
        yh yhVar = this.f;
        if (yhVar != null) {
            yh yhVar2 = yhVar.b == iHashCode ? yhVar : null;
            if (yhVar2 != null) {
                return yhVar2;
            }
        }
        yh yhVar3 = new yh((JsonConfig.MaskingRulesTextMasking) b(listD, strD, ki.l, xi.l), iHashCode);
        this.f = yhVar3;
        return yhVar3;
    }

    public final boolean c() {
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        if (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) {
            return false;
        }
        return sessionReplay.getEtrEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Nullable
    public final Boolean d() {
        b bVar;
        JsonConfig.MaskingRulesImageMasking maskingRulesImageMasking;
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.MaskingRules maskingRules;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        List<JsonConfig.MaskingRulesImageMasking> listC = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null || (maskingRules = sessionReplay.getMaskingRules()) == null) ? null : maskingRules.c();
        if (listC == null || listC.isEmpty()) {
            bVar = null;
        } else {
            String strD = this.c.d();
            int iHashCode = listC.hashCode();
            bVar = this.e;
            if (bVar == null) {
                maskingRulesImageMasking = (JsonConfig.MaskingRulesImageMasking) b(listC, strD, zh.l, mh.l);
                if (maskingRulesImageMasking != null) {
                    bVar = new b(iHashCode, maskingRulesImageMasking.getMaskAllImages());
                    this.e = bVar;
                } else {
                    bVar = null;
                }
            } else {
                if (bVar.b != iHashCode) {
                    bVar = null;
                }
                if (bVar == null) {
                    maskingRulesImageMasking = (JsonConfig.MaskingRulesImageMasking) b(listC, strD, zh.l, mh.l);
                    if (maskingRulesImageMasking != null) {
                        bVar = new b(iHashCode, maskingRulesImageMasking.getMaskAllImages());
                        this.e = bVar;
                    } else {
                        bVar = null;
                    }
                }
            }
        }
        if (bVar != null) {
            return Boolean.valueOf(bVar.a);
        }
        return null;
    }
}

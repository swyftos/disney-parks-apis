package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.LinkedHashMap;
import java.util.regex.PatternSyntaxException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nRemoteTextMaskingRuleCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteTextMaskingRuleCache.kt\ncom/contentsquare/android/internal/features/sessionreplay/config/RemoteTextMaskingRuleCache\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,28:1\n361#2,7:29\n*S KotlinDebug\n*F\n+ 1 RemoteTextMaskingRuleCache.kt\ncom/contentsquare/android/internal/features/sessionreplay/config/RemoteTextMaskingRuleCache\n*L\n19#1:29,7\n*E\n"})
public final class yh {

    @Nullable
    public final JsonConfig.MaskingRulesTextMasking a;
    public final int b;

    @NotNull
    public final LinkedHashMap c = new LinkedHashMap();

    @NotNull
    public final Lazy d = LazyKt.lazy(a.l);

    public static final class a extends Lambda implements Function0<cj.c> {
        public static final a l = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            return new cj.c("RemoteTextMaskingRuleCache");
        }
    }

    public yh(@Nullable JsonConfig.MaskingRulesTextMasking maskingRulesTextMasking, int i) {
        this.a = maskingRulesTextMasking;
        this.b = i;
    }

    @Nullable
    public final Regex a(@Nullable String str) {
        Regex regex = null;
        if (str == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = this.c;
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            try {
                regex = new Regex(str);
            } catch (PatternSyntaxException e) {
                wd.a((cj.c) this.d.getValue(), "Error while parsing remote text masking regex pattern", e);
            }
            linkedHashMap.put(str, regex);
            obj = regex;
        }
        return (Regex) obj;
    }
}

package mr;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lmr/f;", "", "<init>", "()V", "Landroid/content/res/Resources;", "resources", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "a", "(Landroid/content/res/Resources;)Ljava/util/List;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneUtils.kt\ncom/disney/wdpro/eservices_ui/commons/address/util/PhoneUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n11561#2:140\n11896#2,3:141\n1#3:144\n*S KotlinDebug\n*F\n+ 1 PhoneUtils.kt\ncom/disney/wdpro/eservices_ui/commons/address/util/PhoneUtils\n*L\n85#1:140\n85#1:141,3\n*E\n"})
public final class f {
    public static final f INSTANCE = new f();

    private f() {
    }

    @JvmStatic
    public static final List<com.disney.wdpro.support.international_phone_numbers.e> a(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        String[] stringArray = resources.getStringArray(kr.a.profile_country_codes_names_and_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            Intrinsics.checkNotNull(str);
            List listSplit$default = StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null);
            arrayList.add(new com.disney.wdpro.support.international_phone_numbers.e((String) listSplit$default.get(1), (String) listSplit$default.get(0), (String) listSplit$default.get(2)));
        }
        return arrayList;
    }
}

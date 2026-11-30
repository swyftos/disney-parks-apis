package nr;

import as.HawkeyeRawThemesDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lnr/d;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Las/a;", StringUtils.EMPTY, "Lnr/b;", "Las/a$a;", "mapTheme", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "input", "a", "(Las/a;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeThemesContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeThemesContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/change_theme/themes/HawkeyeThemesContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n1617#2,9:20\n1869#2:29\n1870#2:31\n1626#2:32\n1#3:30\n*S KotlinDebug\n*F\n+ 1 HawkeyeThemesContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/change_theme/themes/HawkeyeThemesContentMapper\n*L\n13#1:20,9\n13#1:29\n13#1:31\n13#1:32\n13#1:30\n*E\n"})
public final class d implements ModelMapper<HawkeyeRawThemesDocument, List<? extends HawkeyeLightUpThemeCategory>> {

    @NotNull
    private final ModelMapper<HawkeyeRawThemesDocument.HawkeyeRawCategory, HawkeyeLightUpThemeCategory> mapTheme;

    public d(@NotNull ModelMapper<HawkeyeRawThemesDocument.HawkeyeRawCategory, HawkeyeLightUpThemeCategory> modelMapper) {
        Intrinsics.checkNotNullParameter(modelMapper, "mapTheme");
        this.mapTheme = modelMapper;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<HawkeyeLightUpThemeCategory> map(@NotNull HawkeyeRawThemesDocument input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List<HawkeyeRawThemesDocument.HawkeyeRawCategory> listA = input.a();
        if (listA == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            HawkeyeLightUpThemeCategory hawkeyeLightUpThemeCategory = (HawkeyeLightUpThemeCategory) this.mapTheme.map((HawkeyeRawThemesDocument.HawkeyeRawCategory) it.next());
            if (hawkeyeLightUpThemeCategory != null) {
                arrayList.add(hawkeyeLightUpThemeCategory);
            }
        }
        return arrayList;
    }
}

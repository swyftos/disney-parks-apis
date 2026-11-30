package nr;

import as.HawkeyeRawThemesDocument;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lnr/c;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Las/a$a;", "Lnr/b;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "input", "a", "(Las/a$a;)Lnr/b;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeRawThemeContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeRawThemeContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/change_theme/themes/HawkeyeRawThemeContentMapper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n27#2,2:39\n29#2,3:45\n1563#3:41\n1634#3,3:42\n*S KotlinDebug\n*F\n+ 1 HawkeyeRawThemeContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/change_theme/themes/HawkeyeRawThemeContentMapper\n*L\n17#1:39,2\n17#1:45,3\n24#1:41\n24#1:42,3\n*E\n"})
public final class c implements ModelMapper<HawkeyeRawThemesDocument.HawkeyeRawCategory, HawkeyeLightUpThemeCategory> {

    @NotNull
    private final o crashHelper;

    public c(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeLightUpThemeCategory map(@NotNull HawkeyeRawThemesDocument.HawkeyeRawCategory input) {
        Result.Success failure;
        Intrinsics.checkNotNullParameter(input, "input");
        o oVar = this.crashHelper;
        try {
            if (input.getId() == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (input.getText() == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (input.d() == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String id = input.getId();
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            String text = input.getText();
            String accessibilityText = input.getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = StringUtils.EMPTY;
            }
            TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text, accessibilityText);
            List<HawkeyeRawThemesDocument.HawkeyeRawColorTheme> listD = input.d();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
            for (HawkeyeRawThemesDocument.HawkeyeRawColorTheme hawkeyeRawColorTheme : listD) {
                if (hawkeyeRawColorTheme.getMapIdentifier() == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                if (hawkeyeRawColorTheme.getTitle() == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                if (hawkeyeRawColorTheme.a() == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                String mapIdentifier = hawkeyeRawColorTheme.getMapIdentifier();
                TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                String title = hawkeyeRawColorTheme.getTitle();
                String titleAccessibility = hawkeyeRawColorTheme.getTitleAccessibility();
                if (titleAccessibility == null) {
                    titleAccessibility = StringUtils.EMPTY;
                }
                arrayList.add(new HawkeyeLightUpColorTheme(mapIdentifier, companion2.toAccessibilityText(title, titleAccessibility), hawkeyeRawColorTheme.a()));
            }
            failure = new Result.Success(new HawkeyeLightUpThemeCategory(id, accessibilityText2, arrayList));
            return (HawkeyeLightUpThemeCategory) ResultKt.getData(failure);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }
}

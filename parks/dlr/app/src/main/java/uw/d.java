package uw;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import gu.q;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;
import ww.HawkeyeDateAddedUIModel;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J{\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u009b\u0001\u0010(\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\"0&j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\"`'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120$2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120$2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120$2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+¨\u0006,"}, d2 = {"Luw/d;", "", "Landroid/content/Context;", "context", "Lwr/a;", "simpleMediaContentType", "<init>", "(Landroid/content/Context;Lwr/a;)V", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", hy.c.MEDIA_TYPE, "Lwr/b;", "content", "", "mediaNameAccessibility", "", "currentPosition", "totalMediaCount", "Lkotlin/Function0;", "", "deactivatedStateCtaHandler", "reportAsLostHandler", "mediaFoundHandler", "", "isReportAsLostEnabled", "isActivatedEnabled", "isFoundEnabled", "Lvw/a;", "i", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;Lwr/b;Ljava/lang/String;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZZ)Lvw/a;", "Ljava/time/LocalDateTime;", "dateAdded", "Lww/a;", "d", "(Ljava/time/LocalDateTime;Lwr/b;)Lww/a;", "", "media", "Lkotlin/Function1;", "isDeactivatedEnabled", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "e", "(Ljava/util/List;Lwr/b;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZZ)Lcom/disney/wdpro/ma/support/core/result/Result;", "Landroid/content/Context;", "Lwr/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeSimpleMediaUiItemMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSimpleMediaUiItemMapper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/mapper/HawkeyeSimpleMediaUiItemMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n774#2:197\n865#2,2:198\n1583#2,11:200\n1878#2,2:211\n1880#2:214\n1594#2:215\n1#3:213\n1#3:216\n*S KotlinDebug\n*F\n+ 1 HawkeyeSimpleMediaUiItemMapper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/mapper/HawkeyeSimpleMediaUiItemMapper\n*L\n50#1:197\n50#1:198,2\n50#1:200,11\n50#1:211,2\n50#1:214\n50#1:215\n50#1:213\n*E\n"})
public final class d {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final wr.a simpleMediaContentType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[bs.c.values().length];
            try {
                iArr[bs.c.ACTIVATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bs.c.DEACTIVATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bs.c.LOST_STOLEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bs.c.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public d(@NotNull Context context, @NotNull wr.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "simpleMediaContentType");
        this.context = context;
        this.simpleMediaContentType = aVar;
    }

    private final HawkeyeDateAddedUIModel d(LocalDateTime dateAdded, wr.b content) {
        if (dateAdded == null) {
            return null;
        }
        String str = dateAdded.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNull(str);
        TextWithAccessibility textWithAccessibilityB = content.b(str);
        SpannableString spannableString = new SpannableString(textWithAccessibilityB.getText());
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) textWithAccessibilityB.getText(), str, 0, false, 6, (Object) null));
        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
        if (num != null) {
            spannableString.setSpan(new TextAppearanceSpan(this.context, q.TWDCFont_Heavy_B1_HawkeyeSlate900), num.intValue(), textWithAccessibilityB.getText().length(), 33);
        }
        return new HawkeyeDateAddedUIModel(spannableString, textWithAccessibilityB.getAccessibilityText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function1 function1, HawkeyeGuestProduct hawkeyeGuestProduct) {
        function1.invoke(hawkeyeGuestProduct);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function1 function1, HawkeyeGuestProduct hawkeyeGuestProduct) {
        function1.invoke(hawkeyeGuestProduct);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, HawkeyeGuestProduct hawkeyeGuestProduct) {
        function1.invoke(hawkeyeGuestProduct);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final vw.a i(HawkeyeGuestProduct mediaType, wr.b content, String mediaNameAccessibility, int currentPosition, int totalMediaCount, Function0<Unit> deactivatedStateCtaHandler, Function0<Unit> reportAsLostHandler, Function0<Unit> mediaFoundHandler, boolean isReportAsLostEnabled, boolean isActivatedEnabled, boolean isFoundEnabled) throws NoWhenBranchMatchedException {
        vw.a hawkeyeSimpleMediaActive;
        boolean z = content instanceof wr.b.e;
        MAAssetType mAAssetTypeC = mediaType.c();
        HawkeyeGuestProduct.b bVarE = mediaType.e();
        HawkeyeGuestProduct.b bVar = HawkeyeGuestProduct.b.MAIN_ENTRANCE_PASS;
        TextWithAccessibility textWithAccessibilityL = bVarE == bVar ? content.l(mediaType.f(), "{skuName}") : wr.b.m(content, mediaType.f(), (String) null, 2, (Object) null);
        TextWithAccessibility textWithAccessibilityE = mediaType.e() == bVar ? content.e(mediaType.a(), "{id}") : wr.b.f(content, mediaType.a(), (String) null, 2, (Object) null);
        HawkeyeDateAddedUIModel hawkeyeDateAddedUIModelD = d(mediaType.d(), content);
        TextWithAccessibility textWithAccessibilityN = content.n(currentPosition, totalMediaCount);
        int i = a.$EnumSwitchMapping$0[mediaType.g().ordinal()];
        if (i == 1) {
            hawkeyeSimpleMediaActive = new vw.a.HawkeyeSimpleMediaActive(mAAssetTypeC, textWithAccessibilityL, textWithAccessibilityE, hawkeyeDateAddedUIModelD, textWithAccessibilityN, z, content.i(this.simpleMediaContentType, mediaNameAccessibility, mediaType.f(), true, true, currentPosition, totalMediaCount), isReportAsLostEnabled ? new ww.c.RowWithButton(content.j().d(), content.j().c(), true, content.j().a(), reportAsLostHandler, null, 32, null) : null);
        } else if (i == 2) {
            hawkeyeSimpleMediaActive = new vw.a.HawkeyeSimpleMediaInactive(mAAssetTypeC, textWithAccessibilityL, textWithAccessibilityE, hawkeyeDateAddedUIModelD, textWithAccessibilityN, z, content.i(this.simpleMediaContentType, mediaNameAccessibility, mediaType.f(), true, false, currentPosition, totalMediaCount), isActivatedEnabled ? new ww.c.RowWithButton(content.c().d(), content.c().c(), true, content.c().a(), deactivatedStateCtaHandler, null, 32, null) : null);
        } else {
            if (i != 3) {
                if (i == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            hawkeyeSimpleMediaActive = new vw.a.HawkeyeSimpleMediaLost(mAAssetTypeC, textWithAccessibilityL, textWithAccessibilityE, hawkeyeDateAddedUIModelD, textWithAccessibilityN, z, content.i(this.simpleMediaContentType, mediaNameAccessibility, mediaType.f(), true, true, currentPosition, totalMediaCount), isFoundEnabled ? new ww.c.RowWithButton(content.k().d(), content.k().c(), true, content.k().a(), mediaFoundHandler, null, 32, null) : null);
        }
        return hawkeyeSimpleMediaActive;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<List<vw.a>> e(@NotNull List<HawkeyeGuestProduct> media, @NotNull wr.b content, @NotNull String mediaNameAccessibility, @NotNull final Function1<? super HawkeyeGuestProduct, Unit> deactivatedStateCtaHandler, @NotNull final Function1<? super HawkeyeGuestProduct, Unit> reportAsLostHandler, @NotNull final Function1<? super HawkeyeGuestProduct, Unit> mediaFoundHandler, boolean isReportAsLostEnabled, boolean isDeactivatedEnabled, boolean isActivatedEnabled) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(media, "media");
        wr.b bVar = content;
        Intrinsics.checkNotNullParameter(bVar, "content");
        String str = mediaNameAccessibility;
        Intrinsics.checkNotNullParameter(str, "mediaNameAccessibility");
        Intrinsics.checkNotNullParameter(deactivatedStateCtaHandler, "deactivatedStateCtaHandler");
        Intrinsics.checkNotNullParameter(reportAsLostHandler, "reportAsLostHandler");
        Intrinsics.checkNotNullParameter(mediaFoundHandler, "mediaFoundHandler");
        int size = media.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : media) {
            if (((HawkeyeGuestProduct) obj).e() != HawkeyeGuestProduct.b.UNKNOWN) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final HawkeyeGuestProduct hawkeyeGuestProduct = (HawkeyeGuestProduct) obj2;
            vw.a aVarI = i(hawkeyeGuestProduct, bVar, str, i2, size, new Function0() { // from class: uw.a
                public final Object invoke() {
                    return d.f(deactivatedStateCtaHandler, hawkeyeGuestProduct);
                }
            }, new Function0() { // from class: uw.b
                public final Object invoke() {
                    return d.g(reportAsLostHandler, hawkeyeGuestProduct);
                }
            }, new Function0() { // from class: uw.c
                public final Object invoke() {
                    return d.h(mediaFoundHandler, hawkeyeGuestProduct);
                }
            }, isReportAsLostEnabled, isDeactivatedEnabled, isActivatedEnabled);
            if (aVarI != null) {
                arrayList2.add(aVarI);
            }
            bVar = content;
            str = mediaNameAccessibility;
            i = i2;
        }
        return new Result.Success(arrayList2);
    }
}

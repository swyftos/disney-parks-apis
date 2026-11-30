package com.disney.wdpro.mmdp.manage.factory;

import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.manage.adapter.GuestDigitalPassDelegateAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eJ(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/factory/MmdpPassItemFactory;", "", "<init>", "()V", "createPassesViews", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "passInformationList", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "themeList", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "changeThemeBtnText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "changeListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;", "", "getPassContentDescription", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model$PassContentDescription;", "currentIndex", "", "totalPasses", "guestName", "", "themeName", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpPassItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpPassItemFactory.kt\ncom/disney/wdpro/mmdp/manage/factory/MmdpPassItemFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1573#2:47\n1604#2,3:48\n295#2,2:51\n1607#2:53\n*S KotlinDebug\n*F\n+ 1 MmdpPassItemFactory.kt\ncom/disney/wdpro/mmdp/manage/factory/MmdpPassItemFactory\n*L\n22#1:47\n22#1:48,3\n23#1:51,2\n22#1:53\n*E\n"})
public final class MmdpPassItemFactory {
    @Inject
    public MmdpPassItemFactory() {
    }

    private final GuestDigitalPassDelegateAdapter.Model.PassContentDescription getPassContentDescription(int currentIndex, int totalPasses, String guestName, String themeName) {
        return new GuestDigitalPassDelegateAdapter.Model.PassContentDescription(currentIndex, totalPasses, guestName, themeName);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> createPassesViews(@NotNull List<MmdpDigitalPassInformation> passInformationList, @NotNull List<MmdpPassTheme> themeList, @NotNull MmdpAccessibilityText changeThemeBtnText, @NotNull Function1<? super GuestDigitalPassDelegateAdapter.Model, Unit> changeListener) {
        Object next;
        String text;
        MmdpAccessibilityText name;
        Intrinsics.checkNotNullParameter(passInformationList, "passInformationList");
        Intrinsics.checkNotNullParameter(themeList, "themeList");
        Intrinsics.checkNotNullParameter(changeThemeBtnText, "changeThemeBtnText");
        Intrinsics.checkNotNullParameter(changeListener, "changeListener");
        List listSortedWith = CollectionsKt.sortedWith(passInformationList, MmdpDigitalPassInformation.INSTANCE.getDigitalPassComparator());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        int i = 0;
        for (Object obj : listSortedWith) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MmdpDigitalPassInformation mmdpDigitalPassInformation = (MmdpDigitalPassInformation) obj;
            Iterator<T> it = themeList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((MmdpPassTheme) next).getThemeId(), mmdpDigitalPassInformation.getThemeId()));
            MmdpPassTheme mmdpPassTheme = (MmdpPassTheme) next;
            int size = passInformationList.size();
            String name2 = mmdpDigitalPassInformation.getGuest().getName();
            if (mmdpPassTheme == null || (name = mmdpPassTheme.getName()) == null || (text = name.getText()) == null) {
                text = "placeholder";
            }
            arrayList.add(new GuestDigitalPassDelegateAdapter.Model(mmdpDigitalPassInformation.getPassId(), mmdpDigitalPassInformation.getGuest(), mmdpPassTheme, R.drawable.placeholder_card, changeListener, getPassContentDescription(i2, size, name2, text), changeThemeBtnText));
            i = i2;
        }
        return arrayList;
    }
}

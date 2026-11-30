package com.disney.wdpro.mmdp.partyselection.factory;

import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.adapter.GPaySaveCtaDA;
import com.disney.wdpro.mmdp.common.adapter.PartySelectionMessageDA;
import com.disney.wdpro.mmdp.common.adapter.SectionTitleDA;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpPartySelectionCommonContent;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.partyselection.adapter.GuestSelectionRowDA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\\\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010\u0007\u001a\u00020\u00152\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\\\u0010\u0017\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010\u0007\u001a\u00020\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001cJ\\\u0010\u001f\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0011H\u0002JV\u0010#\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010$\u001a\u00020\u000f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¨\u0006%"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactoryImpl;", "Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactory;", "<init>", "()V", "createViews", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenStaticContent", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "userSelectionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;", "", "changeThemeClickListener", "passes", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "maxPartySelectionReached", "", "createAddPassesViews", "modelList", "", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpAddPassesScreenVariationContent;", "isMaxPartyReached", "createEnrollmentViews", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent;", "getDisclaimerView", "Lcom/disney/wdpro/mmdp/common/adapter/PartySelectionMessageDA$Model;", "infoText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "createMaxPartySelectionReachedMessageView", "mmdpAccessibilityText", "addManagedGuests", "managedGuests", "screenContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "addLoggedInUserPass", "loggedInGuest", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartySelectionAdapterModelsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartySelectionAdapterModelsFactory.kt\ncom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,192:1\n295#2,2:193\n774#2:195\n865#2,2:196\n1573#2:198\n1604#2,4:199\n*S KotlinDebug\n*F\n+ 1 PartySelectionAdapterModelsFactory.kt\ncom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactoryImpl\n*L\n95#1:193,2\n107#1:195\n107#1:196,2\n141#1:198\n141#1:199,4\n*E\n"})
public final class PartySelectionAdapterModelsFactoryImpl implements PartySelectionAdapterModelsFactory {
    @Inject
    public PartySelectionAdapterModelsFactoryImpl() {
    }

    private final void addLoggedInUserPass(List<MADiffUtilAdapterItem> modelList, MmdpUiPass loggedInGuest, Function1<? super GuestSelectionRowDA.Model, Unit> userSelectionListener, Function1<? super GuestSelectionRowDA.Model, Unit> changeThemeClickListener, MmdpPartySelectionCommonContent screenContent, boolean isMaxPartyReached) {
        GuestSelectionRowDA.Model model = new GuestSelectionRowDA.Model(loggedInGuest, R.drawable.placeholder_card, screenContent.getChangeTheme(), loggedInGuest.getOwner().getName() + ",  " + loggedInGuest.getTheme().getName().getText() + ", checkbox, Checked", loggedInGuest.getOwner().getName() + ", checkbox, Unchecked", userSelectionListener, changeThemeClickListener, !isMaxPartyReached || loggedInGuest.getShouldBeProvisioned());
        model.setSelectedForProvision(loggedInGuest.getShouldBeProvisioned());
        modelList.add(model);
    }

    private final void addManagedGuests(List<MADiffUtilAdapterItem> modelList, List<MmdpUiPass> managedGuests, Function1<? super GuestSelectionRowDA.Model, Unit> userSelectionListener, Function1<? super GuestSelectionRowDA.Model, Unit> changeThemeClickListener, MmdpPartySelectionCommonContent screenContent, boolean isMaxPartyReached) {
        List listSortedWith = CollectionsKt.sortedWith(managedGuests, MmdpUiPass.INSTANCE.getGuestsNameComparator());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        int i = 0;
        for (Object obj : listSortedWith) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MmdpUiPass mmdpUiPass = (MmdpUiPass) obj;
            GuestSelectionRowDA.Model model = new GuestSelectionRowDA.Model(mmdpUiPass, R.drawable.placeholder_card, screenContent.getChangeTheme(), mmdpUiPass.getOwner().getName() + ", " + mmdpUiPass.getTheme().getName().getText() + ", checkbox, Checked, " + i2 + " of " + managedGuests.size(), mmdpUiPass.getOwner().getName() + ", checkbox, Unchecked, " + i2 + " of " + managedGuests.size(), userSelectionListener, changeThemeClickListener, !isMaxPartyReached || mmdpUiPass.getShouldBeProvisioned());
            model.setSelectedForProvision(mmdpUiPass.getShouldBeProvisioned());
            arrayList.add(Boolean.valueOf(modelList.add(model)));
            i = i2;
        }
    }

    private final void createAddPassesViews(List<MADiffUtilAdapterItem> modelList, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent screenStaticContent, Function1<? super GuestSelectionRowDA.Model, Unit> userSelectionListener, Function1<? super GuestSelectionRowDA.Model, Unit> changeThemeClickListener, List<MmdpUiPass> passes, boolean isMaxPartyReached) {
        modelList.add(new SectionTitleDA.Model(screenStaticContent.getAddPassesGuestsHeader()));
        addManagedGuests(modelList, passes, userSelectionListener, changeThemeClickListener, screenStaticContent.getCommonContent(), isMaxPartyReached);
    }

    private final void createEnrollmentViews(List<MADiffUtilAdapterItem> modelList, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent screenStaticContent, Function1<? super GuestSelectionRowDA.Model, Unit> userSelectionListener, Function1<? super GuestSelectionRowDA.Model, Unit> changeThemeClickListener, List<MmdpUiPass> passes, boolean isMaxPartyReached) {
        Object next;
        List<MmdpUiPass> list = passes;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MmdpUiPass) next).getOwner().getAccountType() != MmdpDigitalPassInformation.DigitalPassAccountType.PRIMARY);
        MmdpUiPass mmdpUiPass = (MmdpUiPass) next;
        if (mmdpUiPass != null) {
            modelList.add(new SectionTitleDA.Model(screenStaticContent.getLoggedUserPassTitle()));
            addLoggedInUserPass(modelList, mmdpUiPass, userSelectionListener, changeThemeClickListener, screenStaticContent.getCommonContent(), isMaxPartyReached);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MmdpUiPass) obj).getOwner().getAccountType() == MmdpDigitalPassInformation.DigitalPassAccountType.MANAGED) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        modelList.add(new SectionTitleDA.Model(screenStaticContent.getManagedGuestsPassesTitle()));
        addManagedGuests(modelList, arrayList, userSelectionListener, changeThemeClickListener, screenStaticContent.getCommonContent(), isMaxPartyReached);
    }

    private final PartySelectionMessageDA.Model getDisclaimerView(MmdpAccessibilityText infoText) {
        return new PartySelectionMessageDA.Model(infoText, R.string.icon_information, R.color.mmdp_peptasia_interactive);
    }

    @NotNull
    public final PartySelectionMessageDA.Model createMaxPartySelectionReachedMessageView(@NotNull MmdpAccessibilityText mmdpAccessibilityText) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "mmdpAccessibilityText");
        return new PartySelectionMessageDA.Model(mmdpAccessibilityText, R.string.icon_alert, R.color.mmdp_peptasia_interactive);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.partyselection.factory.PartySelectionAdapterModelsFactory
    @NotNull
    public List<MADiffUtilAdapterItem> createViews(@NotNull MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent screenStaticContent, @NotNull Function1<? super GuestSelectionRowDA.Model, Unit> userSelectionListener, @NotNull Function1<? super GuestSelectionRowDA.Model, Unit> changeThemeClickListener, @NotNull List<MmdpUiPass> passes, boolean maxPartySelectionReached) throws NoWhenBranchMatchedException {
        PartySelectionAdapterModelsFactoryImpl partySelectionAdapterModelsFactoryImpl;
        boolean z;
        Intrinsics.checkNotNullParameter(screenStaticContent, "screenStaticContent");
        Intrinsics.checkNotNullParameter(userSelectionListener, "userSelectionListener");
        Intrinsics.checkNotNullParameter(changeThemeClickListener, "changeThemeClickListener");
        Intrinsics.checkNotNullParameter(passes, "passes");
        ArrayList arrayList = new ArrayList();
        if (screenStaticContent instanceof MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent) {
            partySelectionAdapterModelsFactoryImpl = this;
            z = maxPartySelectionReached;
            partySelectionAdapterModelsFactoryImpl.createEnrollmentViews(arrayList, (MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent) screenStaticContent, userSelectionListener, changeThemeClickListener, passes, z);
        } else {
            partySelectionAdapterModelsFactoryImpl = this;
            z = maxPartySelectionReached;
            if (!(screenStaticContent instanceof MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent)) {
                throw new NoWhenBranchMatchedException();
            }
            partySelectionAdapterModelsFactoryImpl.createAddPassesViews(arrayList, (MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent) screenStaticContent, userSelectionListener, changeThemeClickListener, passes, z);
        }
        arrayList.add(partySelectionAdapterModelsFactoryImpl.getDisclaimerView(screenStaticContent.getCommonContent().getImportantInformationDisclaimer()));
        if (z) {
            arrayList.add(partySelectionAdapterModelsFactoryImpl.createMaxPartySelectionReachedMessageView(screenStaticContent.getCommonContent().getMaxPartySelectedGuestMessage()));
        }
        arrayList.add(new GPaySaveCtaDA.Model());
        return CollectionsKt.toList(arrayList);
    }
}

package com.disney.wdpro.park.actionsheet;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Patterns;
import androidx.lifecycle.m0;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.livedata.k;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.facility.model.DynamicActionSheetItem;
import com.disney.wdpro.facility.model.DynamicActionSheetModel;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.actionsheet.model.ActionSheetModel;
import com.disney.wdpro.park.model.DynamicActionItem;
import com.disney.wdpro.support.util.e0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import yn.h;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/park/actionsheet/DynamicActionSheetItemsProvider;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lyn/h;", "dynamicActionSheetRepository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/a;Lyn/h;)V", "", "lottie", "checkAndFormatLottie", "(Ljava/lang/String;)Ljava/lang/String;", "assetPath", "assetFile", "", "isAssetExists", "(Ljava/lang/String;Ljava/lang/String;)Z", "url", "needLogin", "Lcom/disney/wdpro/aligator/NavigationEntry;", "createNavigationEntry", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/actionsheet/model/ActionSheetModel;", "getActionSheet", "()Landroidx/lifecycle/m0;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/a;", "Lyn/h;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicActionSheetItemsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicActionSheetItemsProvider.kt\ncom/disney/wdpro/park/actionsheet/DynamicActionSheetItemsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1617#2,9:130\n1869#2:139\n1870#2:142\n1626#2:143\n1#3:140\n1#3:141\n*S KotlinDebug\n*F\n+ 1 DynamicActionSheetItemsProvider.kt\ncom/disney/wdpro/park/actionsheet/DynamicActionSheetItemsProvider\n*L\n40#1:130,9\n40#1:139\n40#1:142\n40#1:143\n40#1:141\n*E\n"})
public final class DynamicActionSheetItemsProvider {

    @NotNull
    public static final String ASSET_PATH = "actionsheet";

    @NotNull
    public static final String FILE_EXT = ".json";

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final h dynamicActionSheetRepository;
    public static final int $stable = 8;

    @Inject
    public DynamicActionSheetItemsProvider(@NotNull Context context, @NotNull a aVar, @NotNull h hVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(hVar, "dynamicActionSheetRepository");
        this.context = context;
        this.appVersionUtils = aVar;
        this.dynamicActionSheetRepository = hVar;
    }

    private final String checkAndFormatLottie(String lottie) {
        if (lottie == null) {
            return null;
        }
        if (Patterns.WEB_URL.matcher(lottie).matches()) {
            return lottie;
        }
        if (!StringsKt.endsWith(lottie, FILE_EXT, true)) {
            lottie = lottie + FILE_EXT;
        }
        if (!isAssetExists(ASSET_PATH, lottie)) {
            return null;
        }
        if (StringsKt.startsWith(lottie, "actionsheet/", true)) {
            return lottie;
        }
        return "actionsheet/" + lottie;
    }

    private final NavigationEntry<?> createNavigationEntry(String url, Boolean needLogin) {
        if (Patterns.WEB_URL.matcher(url).matches()) {
            IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            if (Intrinsics.areEqual(needLogin, Boolean.TRUE)) {
                NavigationEntry.a aVarWithLoginCheck = bVar.withLoginCheck();
                Intrinsics.checkNotNullExpressionValue(aVarWithLoginCheck, "withLoginCheck(...)");
                bVar = (IntentNavigationEntry.b) aVarWithLoginCheck;
            }
            IntentNavigationEntry intentNavigationEntryM = bVar.m();
            Intrinsics.checkNotNull(intentNavigationEntryM);
            return intentNavigationEntryM;
        }
        DeepLinkNavigationEntry.b bVar2 = new DeepLinkNavigationEntry.b(o0.a(this.context, url));
        if (Intrinsics.areEqual(needLogin, Boolean.TRUE)) {
            NavigationEntry.a aVarWithLoginCheck2 = bVar2.withLoginCheck();
            Intrinsics.checkNotNullExpressionValue(aVarWithLoginCheck2, "withLoginCheck(...)");
            bVar2 = (DeepLinkNavigationEntry.b) aVarWithLoginCheck2;
        }
        DeepLinkNavigationEntry deepLinkNavigationEntryK = bVar2.k();
        Intrinsics.checkNotNull(deepLinkNavigationEntryK);
        return deepLinkNavigationEntryK;
    }

    private final boolean isAssetExists(String assetPath, String assetFile) throws IOException {
        String[] list = this.context.getResources().getAssets().list(assetPath);
        if (list != null) {
            return ArraysKt.contains(list, assetFile);
        }
        return false;
    }

    @NotNull
    public final m0<ActionSheetModel> getActionSheet() {
        List listEmptyList;
        String title;
        String url;
        String minAppVersion;
        DynamicActionSheetModel dynamicActionSheetModelA = this.dynamicActionSheetRepository.a();
        Intrinsics.checkNotNullExpressionValue(dynamicActionSheetModelA, "getActionSheet(...)");
        List<DynamicActionSheetItem> items = dynamicActionSheetModelA.getItems();
        if (items != null) {
            listEmptyList = new ArrayList();
            for (DynamicActionSheetItem dynamicActionSheetItem : items) {
                String id = dynamicActionSheetItem.getId();
                NavigationEntry<?> dynamicActionItem = null;
                if (id != null && !StringsKt.isBlank(id) && (title = dynamicActionSheetItem.getTitle()) != null && !StringsKt.isBlank(title) && (url = dynamicActionSheetItem.getUrl()) != null && !StringsKt.isBlank(url) && (minAppVersion = dynamicActionSheetItem.getMinAppVersion()) != null && !StringsKt.isBlank(minAppVersion) && this.appVersionUtils.b(dynamicActionSheetItem.getMinAppVersion(), true)) {
                    String title2 = dynamicActionSheetItem.getTitle();
                    String str = title2 == null ? "" : title2;
                    String accessibilityTitle = dynamicActionSheetItem.getAccessibilityTitle();
                    String subtitle = dynamicActionSheetItem.getSubtitle();
                    String strQ = e0.q(this.context, dynamicActionSheetItem.getIcon(), a7.icon_information);
                    String strCheckAndFormatLottie = checkAndFormatLottie(dynamicActionSheetItem.getLottie());
                    String lottieURL = dynamicActionSheetItem.getLottieURL();
                    String url2 = dynamicActionSheetItem.getUrl();
                    NavigationEntry<?> navigationEntryCreateNavigationEntry = url2 != null ? createNavigationEntry(url2, dynamicActionSheetItem.getNeedsLogin()) : null;
                    String analyticsActionName = dynamicActionSheetItem.getAnalyticsActionName();
                    dynamicActionItem = new DynamicActionItem(str, subtitle, accessibilityTitle, strQ, strCheckAndFormatLottie, lottieURL, navigationEntryCreateNavigationEntry, analyticsActionName == null ? "" : analyticsActionName);
                }
                if (dynamicActionItem != null) {
                    listEmptyList.add(dynamicActionItem);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return k.a(new ActionSheetModel(dynamicActionSheetModelA.getCloseCta(), listEmptyList));
    }
}

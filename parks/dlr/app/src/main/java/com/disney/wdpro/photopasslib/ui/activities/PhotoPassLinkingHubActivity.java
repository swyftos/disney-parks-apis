package com.disney.wdpro.photopasslib.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.di.PhotoPassComponent;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabType;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubActions;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubFragment;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.support.activities.f;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J)\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004R\u0014\u0010$\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/activities/PhotoPassLinkingHubActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "<init>", "()V", "Lcom/disney/wdpro/commons/f;", "fragment", "", "navigateToFragment", "(Lcom/disney/wdpro/commons/f;)V", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "linkingHubTabType", "Landroid/os/Bundle;", "getFragmentParams", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)Landroid/os/Bundle;", "hubTab", "navigateToAnSpecificTab", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)V", "getDefaultTab", "()Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/photopass/services/model/Association;", "association", "navigateToGallery", "(Lcom/disney/wdpro/photopass/services/model/Association;)V", "navigateToTicketsAndPasses", "ticketsPassesRequestCode", "I", "Lcom/disney/wdpro/photopasslib/di/PhotoPassComponent;", "photoPassComponent", "Lcom/disney/wdpro/photopasslib/di/PhotoPassComponent;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassLinkingHubActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassLinkingHubActivity.kt\ncom/disney/wdpro/photopasslib/ui/activities/PhotoPassLinkingHubActivity\n+ 2 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n618#2,4:156\n1#3:160\n*S KotlinDebug\n*F\n+ 1 PhotoPassLinkingHubActivity.kt\ncom/disney/wdpro/photopasslib/ui/activities/PhotoPassLinkingHubActivity\n*L\n66#1:156,4\n*E\n"})
public final class PhotoPassLinkingHubActivity extends f implements PhotoPassLinkingHubActions {
    private PhotoPassComponent photoPassComponent;
    private PhotoPassConfig photoPassConfig;
    private final int ticketsPassesRequestCode = 1160;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String PHOTO_PASS_LINK_RESULT = "photo_pass_link_result";

    @NotNull
    private static final String PHOTO_PASS_LINKED_TICKETS_PASSES = "photo_pass_linked_tickets_passes";

    @NotNull
    private static final String PHOTO_PASS_TICKETS_PASSES_SUCCESS_MESSAGE = "photo_pass_tickets_passes_success_message";

    @NotNull
    private static final String landPage = PhotoPassLinkingHubFragment.landPage;

    @NotNull
    private static final String TICKETS_PASSES_SUCCESS_MESSAGE = "successMessage";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/activities/PhotoPassLinkingHubActivity$Companion;", "", "<init>", "()V", "PHOTO_PASS_LINK_RESULT", "", "getPHOTO_PASS_LINK_RESULT", "()Ljava/lang/String;", "PHOTO_PASS_LINKED_TICKETS_PASSES", "getPHOTO_PASS_LINKED_TICKETS_PASSES", "PHOTO_PASS_TICKETS_PASSES_SUCCESS_MESSAGE", "getPHOTO_PASS_TICKETS_PASSES_SUCCESS_MESSAGE", PhotoPassLinkingHubFragment.landPage, "getLandPage", "TICKETS_PASSES_SUCCESS_MESSAGE", "getTICKETS_PASSES_SUCCESS_MESSAGE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "linkingHubTabType", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull LinkingHubTabType linkingHubTabType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(linkingHubTabType, "linkingHubTabType");
            Intent intent = new Intent(context, (Class<?>) PhotoPassLinkingHubActivity.class);
            intent.putExtra(getLandPage(), linkingHubTabType);
            return intent;
        }

        @NotNull
        public final String getLandPage() {
            return PhotoPassLinkingHubActivity.landPage;
        }

        @NotNull
        public final String getPHOTO_PASS_LINKED_TICKETS_PASSES() {
            return PhotoPassLinkingHubActivity.PHOTO_PASS_LINKED_TICKETS_PASSES;
        }

        @NotNull
        public final String getPHOTO_PASS_LINK_RESULT() {
            return PhotoPassLinkingHubActivity.PHOTO_PASS_LINK_RESULT;
        }

        @NotNull
        public final String getPHOTO_PASS_TICKETS_PASSES_SUCCESS_MESSAGE() {
            return PhotoPassLinkingHubActivity.PHOTO_PASS_TICKETS_PASSES_SUCCESS_MESSAGE;
        }

        @NotNull
        public final String getTICKETS_PASSES_SUCCESS_MESSAGE() {
            return PhotoPassLinkingHubActivity.TICKETS_PASSES_SUCCESS_MESSAGE;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) PhotoPassLinkingHubActivity.class);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LinkingHubTabType.values().length];
            try {
                iArr[LinkingHubTabType.MANUAL_ENTRY_TAB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkingHubTabType.SCAN_ENTRY_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkingHubTabType.QR_CODE_TAB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    private final LinkingHubTabType getDefaultTab() {
        PhotoPassConfig photoPassConfig = this.photoPassConfig;
        if (photoPassConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPassConfig");
            photoPassConfig = null;
        }
        return photoPassConfig.getParkAffiliation() == PhotoPassPark.WDW ? LinkingHubTabType.SCAN_ENTRY_TAB : LinkingHubTabType.MANUAL_ENTRY_TAB;
    }

    private final Bundle getFragmentParams(LinkingHubTabType linkingHubTabType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(landPage, linkingHubTabType);
        return bundle;
    }

    private final void navigateToAnSpecificTab(LinkingHubTabType hubTab) {
        int i = WhenMappings.$EnumSwitchMapping$0[hubTab.ordinal()];
        if (i == 1) {
            navigateToFragment(PhotoPassLinkingHubFragment.INSTANCE.newInstance(getFragmentParams(LinkingHubTabType.MANUAL_ENTRY_TAB)));
        } else if (i == 2) {
            navigateToFragment(PhotoPassLinkingHubFragment.INSTANCE.newInstance(getFragmentParams(LinkingHubTabType.SCAN_ENTRY_TAB)));
        } else {
            if (i != 3) {
                return;
            }
            navigateToFragment(PhotoPassLinkingHubFragment.INSTANCE.newInstance(getFragmentParams(LinkingHubTabType.QR_CODE_TAB)));
        }
    }

    private final void navigateToFragment(com.disney.wdpro.commons.f fragment) {
        ((d) this).navigator.v(fragment).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubActions
    public void navigateToGallery(@NotNull Association association) {
        Intrinsics.checkNotNullParameter(association, "association");
        Intent intentCreateIntent = GalleryActivity.INSTANCE.createIntent(this);
        intentCreateIntent.putExtra(PHOTO_PASS_LINK_RESULT, (Serializable) association);
        intentCreateIntent.putExtra(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, PhotoPassEntries.LINKING_FLOW);
        ((d) this).navigator.o(new IntentNavigationEntry.b(intentCreateIntent).withAnimations(new com.disney.wdpro.support.anim.d()).q().o().m());
    }

    @Override // com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubActions
    public void navigateToTicketsAndPasses() {
        PhotoPassComponent photoPassComponent = this.photoPassComponent;
        if (photoPassComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPassComponent");
            photoPassComponent = null;
        }
        NavigationEntry<?> linkPassesNavigationEntry = photoPassComponent.getPhotoPassConfig().getLinkPassesNavigationEntry();
        Object target = linkPassesNavigationEntry != null ? linkPassesNavigationEntry.getTarget() : null;
        Intrinsics.checkNotNull(target, "null cannot be cast to non-null type android.content.Intent");
        IntentNavigationEntry.b bVarV = new IntentNavigationEntry.b((Intent) target).withAnimations(linkPassesNavigationEntry != null ? linkPassesNavigationEntry.getAnimations() : null).v(this.ticketsPassesRequestCode);
        if (linkPassesNavigationEntry != null && linkPassesNavigationEntry.isSticky()) {
            bVarV.sticky();
        }
        ((d) this).navigator.o(bVarV.m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Bundle extras;
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.ticketsPassesRequestCode && resultCode == -1) {
            Serializable serializable = (data == null || (extras = data.getExtras()) == null) ? null : extras.getSerializable(TICKETS_PASSES_SUCCESS_MESSAGE);
            Intent intentCreateIntent = GalleryActivity.INSTANCE.createIntent(this);
            intentCreateIntent.putExtra(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, PhotoPassEntries.TICKETS_PASSES_FLOW);
            intentCreateIntent.putExtra(PHOTO_PASS_LINKED_TICKETS_PASSES, true);
            intentCreateIntent.putExtra(PHOTO_PASS_TICKETS_PASSES_SUCCESS_MESSAGE, serializable);
            ((d) this).navigator.o(new IntentNavigationEntry.b(intentCreateIntent).withAnimations(new com.disney.wdpro.support.anim.d()).q().o().m());
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        LinkingHubTabType defaultTab;
        Bundle extras;
        Serializable serializable;
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        PhotoPassComponent photoPassComponent = ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent();
        Intrinsics.checkNotNullExpressionValue(photoPassComponent, "getPhotoPassComponent(...)");
        this.photoPassComponent = photoPassComponent;
        if (photoPassComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPassComponent");
            photoPassComponent = null;
        }
        PhotoPassConfig photoPassConfig = photoPassComponent.getPhotoPassConfig();
        Intrinsics.checkNotNullExpressionValue(photoPassConfig, "getPhotoPassConfig(...)");
        this.photoPassConfig = photoPassConfig;
        Bundle bundle = new Bundle();
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            defaultTab = getDefaultTab();
        } else {
            String str = landPage;
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = extras.getSerializable(str, LinkingHubTabType.class);
            } else {
                Serializable serializable2 = extras.getSerializable(str);
                serializable = (LinkingHubTabType) (serializable2 instanceof LinkingHubTabType ? serializable2 : null);
            }
            defaultTab = (LinkingHubTabType) serializable;
            if (defaultTab == null) {
                defaultTab = getDefaultTab();
            }
        }
        getStackComponent().setTitleAndContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_link_photos)), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_link_photos)));
        getStackComponent().showDismissNavigation();
        bundle.putSerializable(landPage, defaultTab);
        navigateToFragment(PhotoPassLinkingHubFragment.INSTANCE.newInstance(bundle));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        PhotoPassExtensionsUtils.fixEdgeToEdgeFlicker$default(this, 0, 1, null);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull LinkingHubTabType linkingHubTabType) {
        return INSTANCE.createIntent(context, linkingHubTabType);
    }
}

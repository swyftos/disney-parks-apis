package com.disney.wdpro.dine.mvvm.specialrequests.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.AccessibilityFocusDelegateAdapterDecorator;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsFragment;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsResourceWrapper;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsViewModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AboutSpecialRequestAccessibilityDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AboutSpecialRequestsDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsHeaderDescriptionDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsHeaderDescriptionDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreAccessibilityDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestsAdapter;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.recyclerview.a;
import java.util.List;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010 \u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!J'\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/di/SpecialRequestsModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter;", "provideDineConfirmAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsHeaderDescriptionDA;", "dietaryRequestsHeaderDescriptionDA", "provideDietaryRequestsHeaderDescriptionDA", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsHeaderDescriptionDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA;", "dietaryRequestsDA", "provideDietaryRequestsDA", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA;", "accessibilityRequestsHeaderDescriptionDA", "provideAccessibilityRequestsHeaderDescriptionDA", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA;", "accessibilityRequestsDA", "provideAccessibilityRequestsDA", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA;", "aboutSpecialRequestsDA", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestAccessibilityDA;", "accessibilityDA", "provideAboutSpecialRequestsDA", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA;", "learnMoreDA", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreAccessibilityDA;", "learnMoreAccessibilityDA", "provideLearnMoreDA", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapperImpl;", "specialRequestsResourceWrapperImpl", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapper;", "provideSpecialRequestResourceWrapper", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapperImpl;)Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsResourceWrapper;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestsModule {

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "SpecialRequestsDelegateAdapterMap";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<Integer> ACCESSIBILITY_SPECIAL_REQUEST_IDS = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/di/SpecialRequestsModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel;", "factory", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ActionsListener;", "provideDietaryRequestsActionsListener", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ActionsListener;", "provideAccessibilityRequestsActionsListener", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ActionsListener;", "provideAboutSpecialRequestsActionsListener", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA$ActionsListener;", "provideLearnMoreActionsListener", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreDA$ActionsListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "", "", "ACCESSIBILITY_SPECIAL_REQUEST_IDS", "Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSpecialRequestsModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestsModule.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/di/SpecialRequestsModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,112:1\n13#2,3:113\n16#2:117\n13#2,3:118\n16#2:122\n13#2,3:123\n16#2:127\n13#2,3:128\n16#2:132\n13#3:116\n13#3:121\n13#3:126\n13#3:131\n*S KotlinDebug\n*F\n+ 1 SpecialRequestsModule.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/di/SpecialRequestsModule$Companion\n*L\n95#1:113,3\n95#1:117\n100#1:118,3\n100#1:122\n105#1:123,3\n105#1:127\n110#1:128,3\n110#1:132\n95#1:116\n100#1:121\n105#1:126\n110#1:131\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AboutSpecialRequestsDA.ActionsListener provideAboutSpecialRequestsActionsListener(@NotNull SpecialRequestsFragment fragment, @NotNull k<SpecialRequestsViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(SpecialRequestsViewModel.class);
        }

        @NotNull
        public final AccessibilityRequestsDA.ActionsListener provideAccessibilityRequestsActionsListener(@NotNull SpecialRequestsFragment fragment, @NotNull k<SpecialRequestsViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(SpecialRequestsViewModel.class);
        }

        @NotNull
        public final DietaryRequestsDA.ActionsListener provideDietaryRequestsActionsListener(@NotNull SpecialRequestsFragment fragment, @NotNull k<SpecialRequestsViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(SpecialRequestsViewModel.class);
        }

        @NotNull
        public final LearnMoreDA.ActionsListener provideLearnMoreActionsListener(@NotNull SpecialRequestsFragment fragment, @NotNull k<SpecialRequestsViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(SpecialRequestsViewModel.class);
        }

        private Companion() {
        }
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAboutSpecialRequestsDA(@NotNull AboutSpecialRequestsDA aboutSpecialRequestsDA, @NotNull AboutSpecialRequestAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(aboutSpecialRequestsDA, "aboutSpecialRequestsDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(aboutSpecialRequestsDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAccessibilityRequestsDA(@NotNull AccessibilityRequestsDA accessibilityRequestsDA) {
        Intrinsics.checkNotNullParameter(accessibilityRequestsDA, "accessibilityRequestsDA");
        return new AccessibilityFocusDelegateAdapterDecorator(accessibilityRequestsDA, ACCESSIBILITY_SPECIAL_REQUEST_IDS);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAccessibilityRequestsHeaderDescriptionDA(@NotNull AccessibilityRequestsHeaderDescriptionDA accessibilityRequestsHeaderDescriptionDA) {
        Intrinsics.checkNotNullParameter(accessibilityRequestsHeaderDescriptionDA, "accessibilityRequestsHeaderDescriptionDA");
        return accessibilityRequestsHeaderDescriptionDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDietaryRequestsDA(@NotNull DietaryRequestsDA dietaryRequestsDA) {
        Intrinsics.checkNotNullParameter(dietaryRequestsDA, "dietaryRequestsDA");
        return new AccessibilityFocusDelegateAdapterDecorator(dietaryRequestsDA, ACCESSIBILITY_SPECIAL_REQUEST_IDS);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDietaryRequestsHeaderDescriptionDA(@NotNull DietaryRequestsHeaderDescriptionDA dietaryRequestsHeaderDescriptionDA) {
        Intrinsics.checkNotNullParameter(dietaryRequestsHeaderDescriptionDA, "dietaryRequestsHeaderDescriptionDA");
        return dietaryRequestsHeaderDescriptionDA;
    }

    @NotNull
    public final SpecialRequestsAdapter provideDineConfirmAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new SpecialRequestsAdapter(map);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLearnMoreDA(@NotNull LearnMoreDA learnMoreDA, @NotNull LearnMoreAccessibilityDA learnMoreAccessibilityDA) {
        Intrinsics.checkNotNullParameter(learnMoreDA, "learnMoreDA");
        Intrinsics.checkNotNullParameter(learnMoreAccessibilityDA, "learnMoreAccessibilityDA");
        return new a(learnMoreDA, learnMoreAccessibilityDA);
    }

    @NotNull
    public final SpecialRequestsResourceWrapper provideSpecialRequestResourceWrapper(@NotNull SpecialRequestsResourceWrapperImpl specialRequestsResourceWrapperImpl) {
        Intrinsics.checkNotNullParameter(specialRequestsResourceWrapperImpl, "specialRequestsResourceWrapperImpl");
        return specialRequestsResourceWrapperImpl;
    }
}

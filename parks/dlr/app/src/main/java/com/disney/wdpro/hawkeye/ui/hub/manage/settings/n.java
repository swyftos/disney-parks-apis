package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

import gx.SettingsModalItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/n;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/g;", "<init>", "()V", "Lvr/a;", "content", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f;", "toggleStates", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/a0;", "ctaListeners", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;", "a", "(Lvr/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/a0;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n implements g {
    public static final int $stable = 0;

    @Inject
    public n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(SettingsCtaListeners settingsCtaListeners, boolean z) {
        settingsCtaListeners.a().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(SettingsCtaListeners settingsCtaListeners, boolean z) {
        settingsCtaListeners.e().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(SettingsCtaListeners settingsCtaListeners, boolean z) {
        settingsCtaListeners.f().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(SettingsCtaListeners settingsCtaListeners, boolean z) {
        settingsCtaListeners.b().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(SettingsCtaListeners settingsCtaListeners, boolean z) {
        settingsCtaListeners.d().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(SettingsCtaListeners settingsCtaListeners) {
        settingsCtaListeners.c().invoke();
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.settings.g
    @NotNull
    public p.HawkeyeSettingsState a(@NotNull vr.a content, @NotNull f toggleStates, @NotNull final SettingsCtaListeners ctaListeners) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toggleStates, "toggleStates");
        Intrinsics.checkNotNullParameter(ctaListeners, "ctaListeners");
        return new p.HawkeyeSettingsState(content.i(), content.c(), CollectionsKt.listOf(new SettingsModalItem[]{new SettingsModalItem(content.a(), null, toggleStates.getLedsEnabled().getValue(), toggleStates.getLedsEnabled() instanceof z.Changing, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.h
            public final Object invoke(Object obj) {
                return n.h(ctaListeners, ((Boolean) obj).booleanValue());
            }
        }, true), new SettingsModalItem(content.h(), null, toggleStates.getLedBrightnessReduced().getValue(), toggleStates.getLedBrightnessReduced() instanceof z.Changing, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.i
            public final Object invoke(Object obj) {
                return n.i(ctaListeners, ((Boolean) obj).booleanValue());
            }
        }, true), new SettingsModalItem(content.j(), null, toggleStates.getHapticsEnabled().getValue(), toggleStates.getHapticsEnabled() instanceof z.Changing, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.j
            public final Object invoke(Object obj) {
                return n.j(ctaListeners, ((Boolean) obj).booleanValue());
            }
        }, true), new SettingsModalItem(content.e(), content.d(), toggleStates.getGestureAccessibilityEnabled().getValue(), toggleStates.getGestureAccessibilityEnabled() instanceof z.Changing, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.k
            public final Object invoke(Object obj) {
                return n.k(ctaListeners, ((Boolean) obj).booleanValue());
            }
        }, true), new SettingsModalItem(content.g(), content.f(), toggleStates.getInParkExperienceEnabled().getValue(), toggleStates.getInParkExperienceEnabled() instanceof z.Changing, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.l
            public final Object invoke(Object obj) {
                return n.l(ctaListeners, ((Boolean) obj).booleanValue());
            }
        }, true)}), content.b(), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.m
            public final Object invoke() {
                return n.m(ctaListeners);
            }
        });
    }
}

package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000eB1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;", "hapticsEnabled", "inParkExperienceEnabled", "gestureAccessibilityEnabled", "ledsEnabled", "ledBrightnessReduced", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;", "c", "a", "e", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {
    public static final int $stable = 0;

    @NotNull
    private final z gestureAccessibilityEnabled;

    @NotNull
    private final z hapticsEnabled;

    @NotNull
    private final z inParkExperienceEnabled;

    @NotNull
    private final z ledBrightnessReduced;

    @NotNull
    private final z ledsEnabled;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\u00020\n2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\"\u0010\u001a\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f$a;", "", "Lct/f$a;", "toggleStatus", "<init>", "(Lct/f$a;)V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "init", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f;", "a", "(Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;", "hapticsEnabled", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;", "getHapticsEnabled", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/z;)V", "inParkExperienceEnabled", "getInParkExperienceEnabled", "d", "gestureAccessibilityEnabled", "getGestureAccessibilityEnabled", "b", "ledsEnabled", "getLedsEnabled", "f", "ledBrightnessReduced", "getLedBrightnessReduced", "e", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        public static final int $stable = 8;

        @NotNull
        private z gestureAccessibilityEnabled;

        @NotNull
        private z hapticsEnabled;

        @NotNull
        private z inParkExperienceEnabled;

        @NotNull
        private z ledBrightnessReduced;

        @NotNull
        private z ledsEnabled;

        public a(@NotNull ct.f.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "toggleStatus");
            this.hapticsEnabled = new z.ToggleSet(aVar.d());
            this.inParkExperienceEnabled = new z.ToggleSet(aVar.e());
            this.gestureAccessibilityEnabled = new z.ToggleSet(aVar.c());
            this.ledsEnabled = new z.ToggleSet(aVar.g());
            this.ledBrightnessReduced = new z.ToggleSet(aVar.f());
        }

        @NotNull
        public final f a(@NotNull Function1<? super a, Unit> init) {
            Intrinsics.checkNotNullParameter(init, "init");
            init.invoke(this);
            return new f(this.hapticsEnabled, this.inParkExperienceEnabled, this.gestureAccessibilityEnabled, this.ledsEnabled, this.ledBrightnessReduced, null);
        }

        public final void b(@NotNull z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "<set-?>");
            this.gestureAccessibilityEnabled = zVar;
        }

        public final void c(@NotNull z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "<set-?>");
            this.hapticsEnabled = zVar;
        }

        public final void d(@NotNull z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "<set-?>");
            this.inParkExperienceEnabled = zVar;
        }

        public final void e(@NotNull z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "<set-?>");
            this.ledBrightnessReduced = zVar;
        }

        public final void f(@NotNull z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "<set-?>");
            this.ledsEnabled = zVar;
        }
    }

    public /* synthetic */ f(z zVar, z zVar2, z zVar3, z zVar4, z zVar5, DefaultConstructorMarker defaultConstructorMarker) {
        this(zVar, zVar2, zVar3, zVar4, zVar5);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final z getGestureAccessibilityEnabled() {
        return this.gestureAccessibilityEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final z getHapticsEnabled() {
        return this.hapticsEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final z getInParkExperienceEnabled() {
        return this.inParkExperienceEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final z getLedBrightnessReduced() {
        return this.ledBrightnessReduced;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final z getLedsEnabled() {
        return this.ledsEnabled;
    }

    private f(z zVar, z zVar2, z zVar3, z zVar4, z zVar5) {
        this.hapticsEnabled = zVar;
        this.inParkExperienceEnabled = zVar2;
        this.gestureAccessibilityEnabled = zVar3;
        this.ledsEnabled = zVar4;
        this.ledBrightnessReduced = zVar5;
    }
}

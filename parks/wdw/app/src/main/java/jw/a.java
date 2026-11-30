package jw;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import ds.f;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lw.HawkeyeLoadingStage;
import lw.HawkeyeMbpUpdateCta;
import lw.e;
import lw.h;
import lw.i;
import lw.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u00032\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020&*\u00020\u00032\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(J+\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J+\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010*\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J%\u00101\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010*\u001a\u000200¢\u0006\u0004\b1\u00102R\u0016\u00103\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Ljw/a;", "", "Lhr/b;", "Lds/b;", "mbpUpdateScreenContent", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lhr/b;Lcom/disney/wdpro/analytics/o;)V", "Llw/h$c;", "notStartedState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Llw/e;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "i", "(Lds/b;Llw/h$c;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Llw/j;", "problemType", "", "g", "(Llw/j;)Z", "Llw/e$d$a;", "b", "(Lds/b;Llw/j;)Llw/e$d$a;", "Llw/h$d;", "startedState", "j", "(Lds/b;Llw/h$d;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Llw/h$a;", "completeState", "d", "(Lds/b;Llw/h$a;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Llw/i;", "updateType", "Llw/c;", "h", "(Lds/b;Llw/i;)Llw/c;", "isBatteryLevelLow", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "f", "(Lds/b;Z)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Llw/h$e;", "state", "e", "(Lds/b;Llw/h$e;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Llw/h$b;", "a", "(Lds/b;Llw/h$b;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Llw/h;", "c", "(Llw/h;)Lcom/disney/wdpro/ma/support/core/result/Result;", "screenContent", "Lds/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMbpFirmwareUpdateScreenStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpFirmwareUpdateScreenStateFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n295#2,2:272\n295#2,2:274\n295#2,2:276\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpFirmwareUpdateScreenStateFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory\n*L\n165#1:272,2\n171#1:274,2\n177#1:276,2\n*E\n"})
public final class a {
    public static final int $stable = 8;

    @Nullable
    private final ds.b screenContent;

    /* JADX INFO: renamed from: jw.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0183a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.BATTERY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.CONNECTION_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.DOWNLOAD_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j.GENERAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public a(@NotNull hr.b<ds.b> bVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpUpdateScreenContent");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.screenContent = (ds.b) ResultKt.getDataOrReportCrashAndNull(bVar.getContent(), oVar);
    }

    private final Result<e> a(ds.b bVar, h.FindingBand bVar2) {
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        TextWithAccessibility textWithAccessibilityC = bVar.c();
        ds.b.g gVar = (ds.b.g) bVar.d().get(ds.e.FIND_BAND);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(false)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.FindingBand(textWithAccessibilityG, textWithAccessibilityC, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, false, null), bVar2.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(true), true, bVar2.a()) : null));
    }

    private final e.UpdateAvailable.ProblemInformation b(ds.b bVar, j jVar) {
        int i = jVar == null ? -1 : C0183a.$EnumSwitchMapping$0[jVar.ordinal()];
        if (i == 1) {
            return new e.UpdateAvailable.ProblemInformation(false, bVar.f().d());
        }
        if (i == 2) {
            return new e.UpdateAvailable.ProblemInformation(true, bVar.f().a());
        }
        if (i == 3) {
            return new e.UpdateAvailable.ProblemInformation(true, bVar.f().b());
        }
        if (i != 4) {
            return null;
        }
        return new e.UpdateAvailable.ProblemInformation(true, bVar.f().c());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<e> d(ds.b bVar, h.Complete aVar) throws NoWhenBranchMatchedException {
        TextWithAccessibility textWithAccessibilityEmpty;
        ds.b.g gVar = aVar.getIsLinkingFlow() ? (ds.b.g) bVar.d().get(ds.e.CONTINUE) : (ds.b.g) bVar.d().get(ds.e.CLOSE);
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        TextWithAccessibility textWithAccessibilityM = bVar.m();
        MAAssetType.MALottieAsset mALottieAssetC = bVar.e().c();
        HawkeyeLoadingStage hawkeyeLoadingStageH = h(bVar, aVar.getLoaderUpdateType());
        if (hawkeyeLoadingStageH == null) {
            return new Result.Failure(new b());
        }
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(true)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.UpdateSucceeded(textWithAccessibilityG, textWithAccessibilityM, mALottieAssetC, hawkeyeLoadingStageH, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, true, aVar.a()), null));
    }

    private final Result<e> e(ds.b bVar, h.Troubleshooting eVar) {
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        kr.e eVarF = bVar.f().f();
        List listB = bVar.i().b();
        e.Troubleshoot.TroubleshootingLink aVar = new e.Troubleshoot.TroubleshootingLink(bVar.i().a().b(), eVar.b());
        ds.b.g gVar = (ds.b.g) bVar.d().get(ds.e.FIND_BAND);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(true)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.Troubleshoot(textWithAccessibilityG, eVarF, listB, aVar, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, true, eVar.a()), eVar.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(true), true, null) : null));
    }

    private final TextWithAccessibility f(ds.b bVar, boolean z) {
        TextWithAccessibility textWithAccessibility;
        if (z) {
            textWithAccessibility = (TextWithAccessibility) bVar.k().get(ds.a.LOW_BATTERY);
        } else {
            TextWithAccessibility textWithAccessibility2 = (TextWithAccessibility) bVar.k().get(ds.a.NORMAL);
            if (textWithAccessibility2 != null) {
                String str = (String) bVar.b().b().get(f.FIRMWARE);
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                textWithAccessibility = new TextWithAccessibility(StringsKt.replace$default(textWithAccessibility2.getText(), "{time}", str2, false, 4, (Object) null), StringsKt.replace$default(textWithAccessibility2.getAccessibilityText(), "{time}", str2, false, 4, (Object) null));
            } else {
                textWithAccessibility = null;
            }
        }
        return textWithAccessibility == null ? TextWithAccessibility.Companion.empty() : textWithAccessibility;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean g(j problemType) throws NoWhenBranchMatchedException {
        int i = problemType == null ? -1 : C0183a.$EnumSwitchMapping$0[problemType.ordinal()];
        if (i == -1) {
            return true;
        }
        if (i == 1 || i == 2) {
            return false;
        }
        if (i == 3 || i == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final HawkeyeLoadingStage h(ds.b bVar, i iVar) throws NoWhenBranchMatchedException {
        Object next;
        Pair pair;
        Object next2;
        Object next3;
        if (iVar instanceof i.FirmwareUpdate) {
            Iterator it = bVar.n().iterator();
            do {
                if (!it.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it.next();
            } while (((ds.b.c) next3).c() != f.FIRMWARE);
            ds.b.c cVar = (ds.b.c) next3;
            if (cVar == null) {
                return null;
            }
            ds.b.c.a aVar = (ds.b.c.a) cVar.b().get(((i.FirmwareUpdate) iVar).getLoaderStep().name());
            if (aVar == null) {
                return null;
            }
            pair = TuplesKt.to(cVar, aVar);
        } else if (iVar instanceof i.AssetUpdate) {
            Iterator it2 = bVar.n().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((ds.b.c) next2).c() != f.ASSET);
            ds.b.c cVar2 = (ds.b.c) next2;
            if (cVar2 == null) {
                return null;
            }
            ds.b.c.a aVar2 = (ds.b.c.a) cVar2.b().get(((i.AssetUpdate) iVar).getLoaderStep().name());
            if (aVar2 == null) {
                return null;
            }
            pair = TuplesKt.to(cVar2, aVar2);
        } else {
            if (!(iVar instanceof i.AssetAndFirmwareUpdate)) {
                throw new NoWhenBranchMatchedException();
            }
            Iterator it3 = bVar.n().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (((ds.b.c) next).c() != f.ASSET_AND_FIRMWARE);
            ds.b.c cVar3 = (ds.b.c) next;
            if (cVar3 == null) {
                return null;
            }
            ds.b.c.a aVar3 = (ds.b.c.a) cVar3.b().get(((i.AssetAndFirmwareUpdate) iVar).getLoaderStep().name());
            if (aVar3 == null) {
                return null;
            }
            pair = TuplesKt.to(cVar3, aVar3);
        }
        ds.b.c cVar4 = (ds.b.c) pair.component1();
        ds.b.c.a aVar4 = (ds.b.c.a) pair.component2();
        return new HawkeyeLoadingStage(cVar4.a(), aVar4.a(), aVar4.b());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<e> i(ds.b bVar, h.NotStarted cVar) throws NoWhenBranchMatchedException {
        TextWithAccessibility textWithAccessibilityEmpty;
        boolean zG = g(cVar.getProblemType());
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        e.UpdateAvailable.ProblemInformation aVarB = b(bVar, cVar.getProblemType());
        TextWithAccessibility textWithAccessibilityJ = bVar.j();
        TextWithAccessibility textWithAccessibilityA = bVar.a(cVar.getDisplayId());
        TextWithAccessibility textWithAccessibilityL = bVar.l();
        MAAssetType.MALottieAsset mALottieAssetA = cVar.getProblemType() == null ? bVar.e().a() : bVar.e().b();
        TextWithAccessibility textWithAccessibilityF = f(bVar, cVar.getProblemType() == j.BATTERY_LOW);
        ds.b.g gVar = (ds.b.g) bVar.d().get(ds.e.INSTALL);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(zG)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.UpdateAvailable(textWithAccessibilityG, aVarB, textWithAccessibilityJ, textWithAccessibilityA, textWithAccessibilityL, mALottieAssetA, textWithAccessibilityF, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, zG, cVar.b()), cVar.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(true), true, cVar.d()) : null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<e> j(ds.b bVar, h.Started dVar) throws NoWhenBranchMatchedException {
        kr.e eVarE;
        HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta;
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        if (dVar.getShowTakingTooLong()) {
            eVarE = bVar.f().e();
            hawkeyeMbpUpdateCta = null;
        } else {
            eVarE = null;
            hawkeyeMbpUpdateCta = null;
        }
        TextWithAccessibility textWithAccessibilityJ = bVar.j();
        TextWithAccessibility textWithAccessibilityA = bVar.a(dVar.getDisplayId());
        HawkeyeMbpUpdateCta hawkeyeMbpUpdateCta2 = hawkeyeMbpUpdateCta;
        TextWithAccessibility textWithAccessibilityL = bVar.l();
        MAAssetType.MALottieAsset mALottieAssetA = bVar.e().a();
        HawkeyeLoadingStage hawkeyeLoadingStageH = h(bVar, dVar.getLoaderStep());
        if (hawkeyeLoadingStageH == null) {
            return new Result.Failure(new b());
        }
        TextWithAccessibility textWithAccessibilityF = f(bVar, false);
        ds.b.g gVar = (ds.b.g) bVar.d().get(ds.e.INSTALL);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(false)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.UpdateInProgress(textWithAccessibilityG, eVarE, textWithAccessibilityJ, textWithAccessibilityA, textWithAccessibilityL, mALottieAssetA, hawkeyeLoadingStageH, textWithAccessibilityF, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, false, hawkeyeMbpUpdateCta2), dVar.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(false), false, hawkeyeMbpUpdateCta2) : hawkeyeMbpUpdateCta2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<e> c(@NotNull h state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        Result<e> resultA = null;
        if (state instanceof h.NotStarted) {
            ds.b bVar = this.screenContent;
            if (bVar != null) {
                resultA = i(bVar, (h.NotStarted) state);
            }
        } else if (state instanceof h.Started) {
            ds.b bVar2 = this.screenContent;
            if (bVar2 != null) {
                resultA = j(bVar2, (h.Started) state);
            }
        } else if (state instanceof h.Complete) {
            ds.b bVar3 = this.screenContent;
            if (bVar3 != null) {
                resultA = d(bVar3, (h.Complete) state);
            }
        } else if (state instanceof h.Troubleshooting) {
            ds.b bVar4 = this.screenContent;
            if (bVar4 != null) {
                resultA = e(bVar4, (h.Troubleshooting) state);
            }
        } else {
            if (!(state instanceof h.FindingBand)) {
                throw new NoWhenBranchMatchedException();
            }
            ds.b bVar5 = this.screenContent;
            if (bVar5 != null) {
                resultA = a(bVar5, (h.FindingBand) state);
            }
        }
        return resultA == null ? new Result.Failure(new b()) : resultA;
    }
}

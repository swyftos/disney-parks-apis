package wv;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import pr.f;
import yv.HawkeyeLoadingStage;
import yv.HawkeyeMbpUpdateCta;
import yv.e;
import yv.h;
import yv.i;
import yv.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u00032\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020&*\u00020\u00032\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(J+\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J+\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r*\u00020\u00032\u0006\u0010*\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J%\u00101\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010*\u001a\u000200¢\u0006\u0004\b1\u00102R\u0016\u00103\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lwv/a;", "", "Ltq/b;", "Lpr/b;", "mbpUpdateScreenContent", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ltq/b;Lcom/disney/wdpro/analytics/o;)V", "Lyv/h$c;", "notStartedState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyv/e;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "i", "(Lpr/b;Lyv/h$c;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyv/j;", "problemType", "", "g", "(Lyv/j;)Z", "Lyv/e$d$a;", "b", "(Lpr/b;Lyv/j;)Lyv/e$d$a;", "Lyv/h$d;", "startedState", "j", "(Lpr/b;Lyv/h$d;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyv/h$a;", "completeState", "d", "(Lpr/b;Lyv/h$a;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyv/i;", "updateType", "Lyv/c;", "h", "(Lpr/b;Lyv/i;)Lyv/c;", "isBatteryLevelLow", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "f", "(Lpr/b;Z)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lyv/h$e;", "state", "e", "(Lpr/b;Lyv/h$e;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyv/h$b;", "a", "(Lpr/b;Lyv/h$b;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyv/h;", "c", "(Lyv/h;)Lcom/disney/wdpro/ma/support/core/result/Result;", "screenContent", "Lpr/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMbpFirmwareUpdateScreenStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpFirmwareUpdateScreenStateFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n295#2,2:272\n295#2,2:274\n295#2,2:276\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpFirmwareUpdateScreenStateFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory\n*L\n165#1:272,2\n171#1:274,2\n177#1:276,2\n*E\n"})
public final class a {
    public static final int $stable = 8;

    @Nullable
    private final pr.b screenContent;

    /* JADX INFO: renamed from: wv.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0156a {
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

    public a(@NotNull tq.b<pr.b> bVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpUpdateScreenContent");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.screenContent = (pr.b) ResultKt.getDataOrReportCrashAndNull(bVar.getContent(), oVar);
    }

    private final Result<e> a(pr.b bVar, h.FindingBand bVar2) {
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        TextWithAccessibility textWithAccessibilityC = bVar.c();
        pr.b.g gVar = (pr.b.g) bVar.d().get(pr.e.FIND_BAND);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(false)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.FindingBand(textWithAccessibilityG, textWithAccessibilityC, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, false, null), bVar2.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(true), true, bVar2.a()) : null));
    }

    private final e.UpdateAvailable.ProblemInformation b(pr.b bVar, j jVar) {
        int i = jVar == null ? -1 : C0156a.$EnumSwitchMapping$0[jVar.ordinal()];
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
    private final Result<e> d(pr.b bVar, h.Complete aVar) throws NoWhenBranchMatchedException {
        TextWithAccessibility textWithAccessibilityEmpty;
        pr.b.g gVar = aVar.getIsLinkingFlow() ? (pr.b.g) bVar.d().get(pr.e.CONTINUE) : (pr.b.g) bVar.d().get(pr.e.CLOSE);
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        TextWithAccessibility textWithAccessibilityM = bVar.m();
        MAAssetType.MALottieAsset mALottieAssetC = bVar.e().c();
        HawkeyeLoadingStage cVarH = h(bVar, aVar.getLoaderUpdateType());
        if (cVarH == null) {
            return new Result.Failure(new b());
        }
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(true)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.UpdateSucceeded(textWithAccessibilityG, textWithAccessibilityM, mALottieAssetC, cVarH, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, true, aVar.a()), null));
    }

    private final Result<e> e(pr.b bVar, h.Troubleshooting eVar) {
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        wq.e eVarF = bVar.f().f();
        List listB = bVar.i().b();
        e.Troubleshoot.TroubleshootingLink aVar = new e.Troubleshoot.TroubleshootingLink(bVar.i().a().b(), eVar.b());
        pr.b.g gVar = (pr.b.g) bVar.d().get(pr.e.FIND_BAND);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(true)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.Troubleshoot(textWithAccessibilityG, eVarF, listB, aVar, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, true, eVar.a()), eVar.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(true), true, null) : null));
    }

    private final TextWithAccessibility f(pr.b bVar, boolean z) {
        TextWithAccessibility textWithAccessibility;
        if (z) {
            textWithAccessibility = (TextWithAccessibility) bVar.k().get(pr.a.LOW_BATTERY);
        } else {
            TextWithAccessibility textWithAccessibility2 = (TextWithAccessibility) bVar.k().get(pr.a.NORMAL);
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
        int i = problemType == null ? -1 : C0156a.$EnumSwitchMapping$0[problemType.ordinal()];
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
    private final HawkeyeLoadingStage h(pr.b bVar, i iVar) throws NoWhenBranchMatchedException {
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
            } while (((pr.b.c) next3).c() != f.FIRMWARE);
            pr.b.c cVar = (pr.b.c) next3;
            if (cVar == null) {
                return null;
            }
            pr.b.c.a aVar = (pr.b.c.a) cVar.b().get(((i.FirmwareUpdate) iVar).getLoaderStep().name());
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
            } while (((pr.b.c) next2).c() != f.ASSET);
            pr.b.c cVar2 = (pr.b.c) next2;
            if (cVar2 == null) {
                return null;
            }
            pr.b.c.a aVar2 = (pr.b.c.a) cVar2.b().get(((i.AssetUpdate) iVar).getLoaderStep().name());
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
            } while (((pr.b.c) next).c() != f.ASSET_AND_FIRMWARE);
            pr.b.c cVar3 = (pr.b.c) next;
            if (cVar3 == null) {
                return null;
            }
            pr.b.c.a aVar3 = (pr.b.c.a) cVar3.b().get(((i.AssetAndFirmwareUpdate) iVar).getLoaderStep().name());
            if (aVar3 == null) {
                return null;
            }
            pair = TuplesKt.to(cVar3, aVar3);
        }
        pr.b.c cVar4 = (pr.b.c) pair.component1();
        pr.b.c.a aVar4 = (pr.b.c.a) pair.component2();
        return new HawkeyeLoadingStage(cVar4.a(), aVar4.a(), aVar4.b());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<e> i(pr.b bVar, h.NotStarted cVar) throws NoWhenBranchMatchedException {
        TextWithAccessibility textWithAccessibilityEmpty;
        boolean zG = g(cVar.getProblemType());
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        e.UpdateAvailable.ProblemInformation aVarB = b(bVar, cVar.getProblemType());
        TextWithAccessibility textWithAccessibilityJ = bVar.j();
        TextWithAccessibility textWithAccessibilityA = bVar.a(cVar.getDisplayId());
        TextWithAccessibility textWithAccessibilityL = bVar.l();
        MAAssetType.MALottieAsset mALottieAssetA = cVar.getProblemType() == null ? bVar.e().a() : bVar.e().b();
        TextWithAccessibility textWithAccessibilityF = f(bVar, cVar.getProblemType() == j.BATTERY_LOW);
        pr.b.g gVar = (pr.b.g) bVar.d().get(pr.e.INSTALL);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(zG)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.UpdateAvailable(textWithAccessibilityG, aVarB, textWithAccessibilityJ, textWithAccessibilityA, textWithAccessibilityL, mALottieAssetA, textWithAccessibilityF, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, zG, cVar.b()), cVar.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(true), true, cVar.d()) : null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<e> j(pr.b bVar, h.Started dVar) throws NoWhenBranchMatchedException {
        wq.e eVarE;
        HawkeyeMbpUpdateCta dVar2;
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityG = bVar.g();
        if (dVar.getShowTakingTooLong()) {
            eVarE = bVar.f().e();
            dVar2 = null;
        } else {
            eVarE = null;
            dVar2 = null;
        }
        TextWithAccessibility textWithAccessibilityJ = bVar.j();
        TextWithAccessibility textWithAccessibilityA = bVar.a(dVar.getDisplayId());
        HawkeyeMbpUpdateCta dVar3 = dVar2;
        TextWithAccessibility textWithAccessibilityL = bVar.l();
        MAAssetType.MALottieAsset mALottieAssetA = bVar.e().a();
        HawkeyeLoadingStage cVarH = h(bVar, dVar.getLoaderStep());
        if (cVarH == null) {
            return new Result.Failure(new b());
        }
        TextWithAccessibility textWithAccessibilityF = f(bVar, false);
        pr.b.g gVar = (pr.b.g) bVar.d().get(pr.e.INSTALL);
        if (gVar == null || (textWithAccessibilityEmpty = gVar.a(false)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new e.UpdateInProgress(textWithAccessibilityG, eVarE, textWithAccessibilityJ, textWithAccessibilityA, textWithAccessibilityL, mALottieAssetA, cVarH, textWithAccessibilityF, new HawkeyeMbpUpdateCta(textWithAccessibilityEmpty, false, dVar3), dVar.getIsLinkingFlow() ? new HawkeyeMbpUpdateCta(bVar.h().a(false), false, dVar3) : dVar3));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<e> c(@NotNull h state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        Result<e> resultA = null;
        if (state instanceof h.NotStarted) {
            pr.b bVar = this.screenContent;
            if (bVar != null) {
                resultA = i(bVar, (h.NotStarted) state);
            }
        } else if (state instanceof h.Started) {
            pr.b bVar2 = this.screenContent;
            if (bVar2 != null) {
                resultA = j(bVar2, (h.Started) state);
            }
        } else if (state instanceof h.Complete) {
            pr.b bVar3 = this.screenContent;
            if (bVar3 != null) {
                resultA = d(bVar3, (h.Complete) state);
            }
        } else if (state instanceof h.Troubleshooting) {
            pr.b bVar4 = this.screenContent;
            if (bVar4 != null) {
                resultA = e(bVar4, (h.Troubleshooting) state);
            }
        } else {
            if (!(state instanceof h.FindingBand)) {
                throw new NoWhenBranchMatchedException();
            }
            pr.b bVar5 = this.screenContent;
            if (bVar5 != null) {
                resultA = a(bVar5, (h.FindingBand) state);
            }
        }
        return resultA == null ? new Result.Failure(new b()) : resultA;
    }
}

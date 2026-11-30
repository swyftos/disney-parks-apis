package com.disney.wdpro.ma.orion.compose.ui.tipboard.preview;

import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceHeaderDetailsContentConfig;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardDataConfig;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import j3.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/preview/OrionTipBoardExperienceCardDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;", "<init>", "()V", "getOrionTipBoardExperienceCardDataConfig", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardExperienceCardDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardExperienceCardDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/preview/OrionTipBoardExperienceCardDataProvider\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,141:1\n1574#2:142\n1394#2,6:143\n1394#2,6:149\n1574#2:155\n1394#2,6:156\n1394#2,6:162\n1574#2:168\n1394#2,6:169\n1394#2,6:175\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardExperienceCardDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/preview/OrionTipBoardExperienceCardDataProvider\n*L\n35#1:142\n37#1:143,6\n43#1:149,6\n76#1:155\n78#1:156,6\n84#1:162,6\n116#1:168\n118#1:169,6\n124#1:175,6\n*E\n"})
public final class OrionTipBoardExperienceCardDataProvider implements a<OrionTipBoardExperienceCardDataConfig> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<OrionTipBoardExperienceCardDataConfig> values = SequencesKt.sequenceOf(getOrionTipBoardExperienceCardDataConfig());

    private final OrionTipBoardExperienceCardDataConfig getOrionTipBoardExperienceCardDataConfig() {
        OrionExperienceHeaderDetailsContentConfig orionExperienceHeaderDetailsContentConfig = new OrionExperienceHeaderDetailsContentConfig(new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null), "Buzz Lightyear's Space Ranger Spin", "Today, Feb 15", null, null, null, 56, null);
        e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
        OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
        int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getBlackFont16SpanStyle());
        try {
            bVar.n("55 ");
            Unit unit = Unit.INSTANCE;
            bVar.s(iW);
            int iW2 = bVar.w(orionTipBoardActionItemComposableDefaults.getRomanFont14SpanStyle());
            try {
                bVar.n("Minutes");
                bVar.s(iW2);
                OrionActionItemConfigurationModel orionActionItemConfigurationModel = new OrionActionItemConfigurationModel(null, "Standby Line", "View Details", false, false, bVar.x(), orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), true, null, null, "PAM_BOOKING", new Function0() { // from class: p00.d
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, 793, null);
                OrionActionItemIconConfiguration orionActionItemIconConfiguration = new OrionActionItemIconConfiguration(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null));
                e.b bVar2 = new e.b(0, 1, (DefaultConstructorMarker) null);
                int iW3 = bVar2.w(orionTipBoardActionItemComposableDefaults.getRomanFont14SpanStyle());
                try {
                    bVar2.n("Selected for ");
                    bVar2.s(iW3);
                    int iW4 = bVar2.w(orionTipBoardActionItemComposableDefaults.getBlackFont16SpanStyle());
                    try {
                        bVar2.n("2:13 PM - 5:13 PM");
                        bVar2.s(iW4);
                        OrionActionItemConfigurationModel orionActionItemConfigurationModel2 = new OrionActionItemConfigurationModel(orionActionItemIconConfiguration, "Individual Lightning Lane", "Purchase Another", false, true, bVar2.x(), orionTipBoardActionItemComposableDefaults.getBookedStateActionItemColorInformation(), true, null, null, "PAM_BOOKING", new Function0() { // from class: p00.e
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        }, 768, null);
                        OrionActionItemIconConfiguration orionActionItemIconConfiguration2 = new OrionActionItemIconConfiguration(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null));
                        e.b bVar3 = new e.b(0, 1, (DefaultConstructorMarker) null);
                        int iW5 = bVar3.w(orionTipBoardActionItemComposableDefaults.getRomanFont14SpanStyle());
                        try {
                            bVar3.n("Selected for ");
                            bVar3.s(iW5);
                            int iW6 = bVar3.w(orionTipBoardActionItemComposableDefaults.getBlackFont16SpanStyle());
                            try {
                                bVar3.n("2:13 PM - 5:13 PM");
                                return new OrionTipBoardExperienceCardDataConfig(orionExperienceHeaderDetailsContentConfig, CollectionsKt.listOf(new OrionActionItemConfigurationModel[]{orionActionItemConfigurationModel, orionActionItemConfigurationModel2, new OrionActionItemConfigurationModel(orionActionItemIconConfiguration2, "Disney Genie+", null, true, true, bVar3.x(), orionTipBoardActionItemComposableDefaults.getBookedStateActionItemColorInformation(), true, null, null, "PAM_BOOKING", new Function0() { // from class: p00.f
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                }, 772, null)}), new Function0() { // from class: p00.g
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                });
                            } finally {
                                bVar3.s(iW6);
                            }
                        } catch (Throwable th) {
                            bVar3.s(iW5);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        bVar2.s(iW4);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    bVar2.s(iW3);
                    throw th3;
                }
            } catch (Throwable th4) {
                bVar.s(iW2);
                throw th4;
            }
        } catch (Throwable th5) {
            bVar.s(iW);
            throw th5;
        }
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionTipBoardExperienceCardDataConfig> getValues() {
        return this.values;
    }
}

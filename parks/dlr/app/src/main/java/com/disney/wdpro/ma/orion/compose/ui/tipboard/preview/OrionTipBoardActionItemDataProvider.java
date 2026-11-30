package com.disney.wdpro.ma.orion.compose.ui.tipboard.preview;

import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemIconConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableDefaults;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import j3.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/preview/OrionTipBoardActionItemDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "<init>", "()V", "getGeniePlusActionItemModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "getStandByActionItemModel", "getEAActionItemModel", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardActionItemDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardActionItemDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/preview/OrionTipBoardActionItemDataProvider\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,132:1\n1574#2:133\n1394#2,6:134\n1394#2,6:140\n1574#2:146\n1394#2,6:147\n1394#2,6:153\n1574#2:159\n1394#2,6:160\n1394#2,6:166\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardActionItemDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/preview/OrionTipBoardActionItemDataProvider\n*L\n43#1:133\n45#1:134,6\n51#1:140,6\n68#1:146\n70#1:147,6\n76#1:153,6\n111#1:159\n113#1:160,6\n119#1:166,6\n*E\n"})
public final class OrionTipBoardActionItemDataProvider implements a<OrionActionItemConfigurationModel> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<OrionActionItemConfigurationModel> values = SequencesKt.sequenceOf(new OrionActionItemConfigurationModel[]{getStandByActionItemModel(), getEAActionItemModel(), getGeniePlusActionItemModel()});

    private final OrionActionItemConfigurationModel getEAActionItemModel() {
        OrionActionItemIconConfiguration orionActionItemIconConfiguration = new OrionActionItemIconConfiguration(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null));
        e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
        OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
        int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getRomanFont14SpanStyle());
        try {
            bVar.n("Selected for ");
            Unit unit = Unit.INSTANCE;
            bVar.s(iW);
            int iW2 = bVar.w(orionTipBoardActionItemComposableDefaults.getBlackFont16SpanStyle());
            try {
                bVar.n("2:13 PM - 5:13 PM");
                return new OrionActionItemConfigurationModel(orionActionItemIconConfiguration, "Individual Lightning Lane", "Purchase Another", false, true, bVar.x(), orionTipBoardActionItemComposableDefaults.getBookedStateActionItemColorInformation(), true, null, null, "PAM_BOOKING", new Function0() { // from class: p00.c
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, 768, null);
            } finally {
                bVar.s(iW2);
            }
        } catch (Throwable th) {
            bVar.s(iW);
            throw th;
        }
    }

    private final OrionActionItemConfigurationModel getGeniePlusActionItemModel() {
        OrionActionItemIconConfiguration orionActionItemIconConfiguration = new OrionActionItemIconConfiguration(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue55b", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null));
        e.b bVar = new e.b(0, 1, (DefaultConstructorMarker) null);
        OrionTipBoardActionItemComposableDefaults orionTipBoardActionItemComposableDefaults = OrionTipBoardActionItemComposableDefaults.INSTANCE;
        int iW = bVar.w(orionTipBoardActionItemComposableDefaults.getRomanFont14SpanStyle());
        try {
            bVar.n("Selected for ");
            Unit unit = Unit.INSTANCE;
            bVar.s(iW);
            int iW2 = bVar.w(orionTipBoardActionItemComposableDefaults.getBlackFont16SpanStyle());
            try {
                bVar.n("2:13 PM - 5:13 PM");
                return new OrionActionItemConfigurationModel(orionActionItemIconConfiguration, "Disney Genie+", null, true, true, bVar.x(), orionTipBoardActionItemComposableDefaults.getBookedStateActionItemColorInformation(), true, null, null, "PAM_BOOKING", new Function0() { // from class: p00.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, 772, null);
            } finally {
                bVar.s(iW2);
            }
        } catch (Throwable th) {
            bVar.s(iW);
            throw th;
        }
    }

    private final OrionActionItemConfigurationModel getStandByActionItemModel() {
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
                return new OrionActionItemConfigurationModel(null, "Standby Line", "View Details", false, false, bVar.x(), orionTipBoardActionItemComposableDefaults.getNonBookedStateActionItemColorInformation(), true, null, null, "PAM_BOOKING", new Function0() { // from class: p00.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, 793, null);
            } finally {
                bVar.s(iW2);
            }
        } catch (Throwable th) {
            bVar.s(iW);
            throw th;
        }
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionActionItemConfigurationModel> getValues() {
        return this.values;
    }
}

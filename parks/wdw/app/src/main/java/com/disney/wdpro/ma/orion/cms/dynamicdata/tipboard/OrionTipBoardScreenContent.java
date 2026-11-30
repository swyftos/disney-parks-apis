package com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001:JÁ\u0001Â\u0001Ã\u0001Ä\u0001Å\u0001Æ\u0001Ç\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001Î\u0001Ï\u0001Ð\u0001Ñ\u0001Ò\u0001Ó\u0001Ô\u0001Õ\u0001Ö\u0001×\u0001Ø\u0001Ù\u0001Ú\u0001Û\u0001Ü\u0001Ý\u0001Þ\u0001ß\u0001à\u0001á\u0001â\u0001ã\u0001ä\u0001å\u0001BÝ\u0003\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u0003\u0012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u0003\u0012\u0006\u0010$\u001a\u00020\u0005\u0012\u0006\u0010%\u001a\u00020\u0005\u0012\u0006\u0010&\u001a\u00020\u0005\u0012\u0006\u0010'\u001a\u00020\u0005\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020\"\u0012\u0006\u0010+\u001a\u00020\u0005\u0012\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0\u0003\u0012\u0006\u0010.\u001a\u00020/\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00101\u001a\u00020/\u0012\u0006\u00102\u001a\u00020/\u0012\u0006\u00103\u001a\u00020/\u0012\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002050\u00030\u0003\u0012\u0006\u00106\u001a\u000207\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u00109\u001a\u000207\u0012\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010;\u001a\u00020<\u0012\u0006\u0010=\u001a\u00020>\u0012\u0006\u0010?\u001a\u00020@\u0012\u0006\u0010A\u001a\u00020B\u0012\b\u0010C\u001a\u0004\u0018\u00010D\u0012\u0006\u0010E\u001a\u000207\u0012\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020G0\u0003\u0012\u0006\u0010H\u001a\u00020\u0005¢\u0006\u0004\bI\u0010JJ\u0013\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001J\u0016\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0016\u0010\u008f\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\bHÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0094\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010\u0095\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010\u0096\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010\u0097\u0001\u001a\u00020\u0012HÆ\u0003J\n\u0010\u0098\u0001\u001a\u00020\u0014HÆ\u0003J\n\u0010\u0099\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010\u009a\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u001cHÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u001eHÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020 HÆ\u0003J\u0016\u0010\u009f\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u0003HÆ\u0003J\u0016\u0010 \u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u0003HÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010£\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¤\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¥\u0001\u001a\u00020)HÆ\u0003J\n\u0010¦\u0001\u001a\u00020\"HÆ\u0003J\n\u0010§\u0001\u001a\u00020\u0005HÆ\u0003J\u0016\u0010¨\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0\u0003HÆ\u0003J\n\u0010©\u0001\u001a\u00020/HÆ\u0003J\n\u0010ª\u0001\u001a\u00020/HÆ\u0003J\n\u0010«\u0001\u001a\u00020/HÆ\u0003J\n\u0010¬\u0001\u001a\u00020/HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020/HÆ\u0003J\"\u0010®\u0001\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002050\u00030\u0003HÆ\u0003J\n\u0010¯\u0001\u001a\u000207HÆ\u0003J\n\u0010°\u0001\u001a\u000207HÆ\u0003J\n\u0010±\u0001\u001a\u000207HÆ\u0003J\u0016\u0010²\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\n\u0010³\u0001\u001a\u00020<HÆ\u0003J\n\u0010´\u0001\u001a\u00020>HÆ\u0003J\n\u0010µ\u0001\u001a\u00020@HÆ\u0003J\n\u0010¶\u0001\u001a\u00020BHÆ\u0003J\f\u0010·\u0001\u001a\u0004\u0018\u00010DHÆ\u0003J\n\u0010¸\u0001\u001a\u000207HÆ\u0003J\u0016\u0010¹\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020G0\u0003HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u0005HÆ\u0003Jº\u0004\u0010»\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u00032\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u00032\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\"2\b\b\u0002\u0010+\u001a\u00020\u00052\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0\u00032\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020/2\b\b\u0002\u00103\u001a\u00020/2 \b\u0002\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002050\u00030\u00032\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u0002072\b\b\u0002\u00109\u001a\u0002072\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010;\u001a\u00020<2\b\b\u0002\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020B2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010E\u001a\u0002072\u0014\b\u0002\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020G0\u00032\b\b\u0002\u0010H\u001a\u00020\u0005HÆ\u0001J\u0015\u0010¼\u0001\u001a\u0002072\t\u0010½\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010¾\u0001\u001a\u00030¿\u0001HÖ\u0001J\n\u0010À\u0001\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010LR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bR\u0010QR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010QR\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u001d\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010LR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010LR\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bl\u0010QR\u0011\u0010%\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bm\u0010QR\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bn\u0010QR\u0011\u0010'\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bo\u0010QR\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0011\u0010*\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0011\u0010+\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bt\u0010QR\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010LR\u0011\u0010.\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u0011\u00100\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bx\u0010wR\u0011\u00101\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\by\u0010wR\u0011\u00102\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bz\u0010wR\u0011\u00103\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b{\u0010wR)\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002050\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010LR\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b6\u0010}R\u0011\u00108\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u0010}R\u0011\u00109\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b9\u0010}R\u001d\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010LR\u0012\u0010;\u001a\u00020<¢\u0006\t\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0013\u0010=\u001a\u00020>¢\u0006\n\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0013\u0010?\u001a\u00020@¢\u0006\n\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0013\u0010A\u001a\u00020B¢\u0006\n\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0015\u0010C\u001a\u0004\u0018\u00010D¢\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0011\u0010E\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\bE\u0010}R\u001e\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020G0\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010LR\u0012\u0010H\u001a\u00020\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010Q¨\u0006æ\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "", "ptrStates", "", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "locationStates", "entitlementOfferGroupsContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupsContent;", "changeLocationCta", "editSelections", "noPreferredExperiences", "itemAccessibility", "experienceLoader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoaderContent;", "onboardingSuggestionBox", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionOnboardingSuggestionBoxContent;", "standByOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionStandByOfferContent;", "nextShowOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;", "virtualQueueOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "eaOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionEaOfferContent;", "flexOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionFlexOfferContent;", "mobileOrderOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionMobileOrderOfferContent;", "walkUpOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionWalkUpOfferContent;", "dineReservationOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionDineReservationOfferContent;", "closedExperienceStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "entitlements", "moreExperiencesSection", "unavailableExperiencesSection", "noExperiencesAvailableInfo", "legalDisclaimer", "experienceLoadError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoadingErrorContent;", "backToTopCta", "changeLocationModalTitle", "parksThemeConfig", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$ParksThemeConfigContent;", "bannerContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;", "bannerContentUnavailable", "bannerContentNotPurchased", "bannerContentNotPurchasedWithPrice", "bannerContentUnavailableNotPurchased", "tipBoardGeniePlusBannerStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerStateContent;", "isGeniePlusStaticBannerEnabled", "", "isEnablePreArrivalPlanning", "isEnablePremier", "lightningLaneNavigation", "tipBoardHalfStackContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackContent;", "tipBoardBannerV2Content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content;", "lightningLaneToggle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionLightningLaneToggleContent;", "tipBoardBundleBannerContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerContent;", "tipBoardBannerBackgroundColor", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerBackgroundData;", "isBRCBrandingDisplayed", "tipBoardBrcContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBrcCommonContent;", "screenTitle", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupsContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoaderContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionOnboardingSuggestionBoxContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionStandByOfferContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionEaOfferContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionFlexOfferContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionMobileOrderOfferContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionWalkUpOfferContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionDineReservationOfferContent;Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoadingErrorContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;Ljava/util/Map;ZZZLjava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionLightningLaneToggleContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerBackgroundData;ZLjava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPtrStates", "()Ljava/util/Map;", "getLocationStates", "getEntitlementOfferGroupsContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupsContent;", "getChangeLocationCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getEditSelections", "getNoPreferredExperiences", "getItemAccessibility", "()Ljava/lang/String;", "getExperienceLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoaderContent;", "getOnboardingSuggestionBox", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionOnboardingSuggestionBoxContent;", "getStandByOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionStandByOfferContent;", "getNextShowOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;", "getVirtualQueueOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "getEaOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionEaOfferContent;", "getFlexOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionFlexOfferContent;", "getMobileOrderOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionMobileOrderOfferContent;", "getWalkUpOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionWalkUpOfferContent;", "getDineReservationOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionDineReservationOfferContent;", "getClosedExperienceStates", "getEntitlements", "getMoreExperiencesSection", "getUnavailableExperiencesSection", "getNoExperiencesAvailableInfo", "getLegalDisclaimer", "getExperienceLoadError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoadingErrorContent;", "getBackToTopCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getChangeLocationModalTitle", "getParksThemeConfig", "getBannerContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;", "getBannerContentUnavailable", "getBannerContentNotPurchased", "getBannerContentNotPurchasedWithPrice", "getBannerContentUnavailableNotPurchased", "getTipBoardGeniePlusBannerStates", "()Z", "getLightningLaneNavigation", "getTipBoardHalfStackContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackContent;", "getTipBoardBannerV2Content", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content;", "getLightningLaneToggle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionLightningLaneToggleContent;", "getTipBoardBundleBannerContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerContent;", "getTipBoardBannerBackgroundColor", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerBackgroundData;", "getTipBoardBrcContent", "getScreenTitle", "getLocationState", "locationState", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$LocationStates;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "copy", "equals", "other", "hashCode", "", "toString", "OrionExperienceLoaderContent", "OrionOnboardingSuggestionBoxContent", "OrionStandByOfferContent", "OrionNextShowOfferContent", "OrionVirtualQueueOfferContent", "OrionEaOfferContent", "OrionFlexOfferContent", "OrionMobileOrderOfferContent", "OrionLightningLaneToggleContent", "OrionWalkUpOfferContent", "OrionDineReservationOfferContent", "OrionExperienceLoadingErrorContent", "OfferButtonStateContent", "PTRStates", "LocationStates", "EntitlementStates", "ParksThemeConfigContent", "EntitlementOfferGroupsContent", "EntitlementOfferGroupContent", "OrionBannerContent", "TipBoardBannerStateContent", "TipBoardBannerV2Content", "TipBoardBundleBannerContent", "LLEntranceBanner", "BackgroundImageContent", "TipBoardPremiumBundleBanner", "TipBoardMultiPassBundleBannerContent", "BundleBannerContent", "TipBoardBundleBannerData", "CommonCtaBundleContent", "CtaMultiPassBundleContent", "CtaPremiumBundleContent", "TipBoardHalfStackContent", "TipBoardHalfStackProductContent", "TipBoardHalfStackProductCTA", "TipBoardBannerBackgroundData", "TipBoardBrcCommonContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTipBoardScreenContent {

    @NotNull
    private final OrionTextWithIcon backToTopCta;

    @NotNull
    private final OrionBannerContent bannerContent;

    @NotNull
    private final OrionBannerContent bannerContentNotPurchased;

    @NotNull
    private final OrionBannerContent bannerContentNotPurchasedWithPrice;

    @NotNull
    private final OrionBannerContent bannerContentUnavailable;

    @NotNull
    private final OrionBannerContent bannerContentUnavailableNotPurchased;

    @NotNull
    private final TextWithAccessibility changeLocationCta;

    @NotNull
    private final TextWithAccessibility changeLocationModalTitle;

    @NotNull
    private final Map<String, OrionTextWithIcon> closedExperienceStates;

    @NotNull
    private final OrionDineReservationOfferContent dineReservationOffer;

    @NotNull
    private final OrionEaOfferContent eaOffer;

    @NotNull
    private final TextWithAccessibility editSelections;

    @NotNull
    private final EntitlementOfferGroupsContent entitlementOfferGroupsContent;

    @NotNull
    private final Map<String, OrionTextWithIcon> entitlements;

    @NotNull
    private final OrionExperienceLoadingErrorContent experienceLoadError;

    @NotNull
    private final OrionExperienceLoaderContent experienceLoader;

    @NotNull
    private final OrionFlexOfferContent flexOffer;
    private final boolean isBRCBrandingDisplayed;
    private final boolean isEnablePreArrivalPlanning;
    private final boolean isEnablePremier;
    private final boolean isGeniePlusStaticBannerEnabled;

    @NotNull
    private final String itemAccessibility;

    @NotNull
    private final TextWithAccessibility legalDisclaimer;

    @NotNull
    private final Map<String, String> lightningLaneNavigation;

    @NotNull
    private final OrionLightningLaneToggleContent lightningLaneToggle;

    @NotNull
    private final Map<String, TextWithAccessibility> locationStates;

    @NotNull
    private final OrionMobileOrderOfferContent mobileOrderOffer;

    @NotNull
    private final TextWithAccessibility moreExperiencesSection;

    @NotNull
    private final OrionNextShowOfferContent nextShowOffer;

    @NotNull
    private final TextWithAccessibility noExperiencesAvailableInfo;

    @NotNull
    private final TextWithAccessibility noPreferredExperiences;

    @NotNull
    private final OrionOnboardingSuggestionBoxContent onboardingSuggestionBox;

    @NotNull
    private final Map<String, ParksThemeConfigContent> parksThemeConfig;

    @NotNull
    private final Map<String, TextWithAccessibility> ptrStates;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final OrionStandByOfferContent standByOffer;

    @Nullable
    private final TipBoardBannerBackgroundData tipBoardBannerBackgroundColor;

    @NotNull
    private final TipBoardBannerV2Content tipBoardBannerV2Content;

    @NotNull
    private final Map<String, TipBoardBrcCommonContent> tipBoardBrcContent;

    @NotNull
    private final TipBoardBundleBannerContent tipBoardBundleBannerContent;

    @NotNull
    private final Map<String, Map<String, TipBoardBannerStateContent>> tipBoardGeniePlusBannerStates;

    @NotNull
    private final TipBoardHalfStackContent tipBoardHalfStackContent;

    @NotNull
    private final TextWithAccessibility unavailableExperiencesSection;

    @NotNull
    private final OrionVirtualQueueOfferContent virtualQueueOffer;

    @NotNull
    private final OrionWalkUpOfferContent walkUpOffer;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BackgroundImageContent;", "", "multiPassImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "premierImage", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getMultiPassImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getPremierImage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BackgroundImageContent {

        @NotNull
        private final MAAssetType multiPassImage;

        @NotNull
        private final MAAssetType premierImage;

        public BackgroundImageContent(@NotNull MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2) {
            Intrinsics.checkNotNullParameter(mAAssetType, "multiPassImage");
            Intrinsics.checkNotNullParameter(mAAssetType2, "premierImage");
            this.multiPassImage = mAAssetType;
            this.premierImage = mAAssetType2;
        }

        public static /* synthetic */ BackgroundImageContent copy$default(BackgroundImageContent backgroundImageContent, MAAssetType mAAssetType, MAAssetType mAAssetType2, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = backgroundImageContent.multiPassImage;
            }
            if ((i & 2) != 0) {
                mAAssetType2 = backgroundImageContent.premierImage;
            }
            return backgroundImageContent.copy(mAAssetType, mAAssetType2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getMultiPassImage() {
            return this.multiPassImage;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getPremierImage() {
            return this.premierImage;
        }

        @NotNull
        public final BackgroundImageContent copy(@NotNull MAAssetType multiPassImage, @NotNull MAAssetType premierImage) {
            Intrinsics.checkNotNullParameter(multiPassImage, "multiPassImage");
            Intrinsics.checkNotNullParameter(premierImage, "premierImage");
            return new BackgroundImageContent(multiPassImage, premierImage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackgroundImageContent)) {
                return false;
            }
            BackgroundImageContent backgroundImageContent = (BackgroundImageContent) other;
            return Intrinsics.areEqual(this.multiPassImage, backgroundImageContent.multiPassImage) && Intrinsics.areEqual(this.premierImage, backgroundImageContent.premierImage);
        }

        @NotNull
        public final MAAssetType getMultiPassImage() {
            return this.multiPassImage;
        }

        @NotNull
        public final MAAssetType getPremierImage() {
            return this.premierImage;
        }

        public int hashCode() {
            return (this.multiPassImage.hashCode() * 31) + this.premierImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackgroundImageContent(multiPassImage=" + this.multiPassImage + ", premierImage=" + this.premierImage + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J5\u0010\u000e\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BundleBannerContent;", "", "tipBoardPurchasedBundleBannerStates", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "tipBoardNotPurchasedBundleBannerStates", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getTipBoardPurchasedBundleBannerStates", "()Ljava/util/Map;", "getTipBoardNotPurchasedBundleBannerStates", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BundleBannerContent {

        @NotNull
        private final Map<String, TipBoardBundleBannerData> tipBoardNotPurchasedBundleBannerStates;

        @NotNull
        private final Map<String, TipBoardBundleBannerData> tipBoardPurchasedBundleBannerStates;

        public BundleBannerContent(@NotNull Map<String, TipBoardBundleBannerData> map, @NotNull Map<String, TipBoardBundleBannerData> map2) {
            Intrinsics.checkNotNullParameter(map, "tipBoardPurchasedBundleBannerStates");
            Intrinsics.checkNotNullParameter(map2, "tipBoardNotPurchasedBundleBannerStates");
            this.tipBoardPurchasedBundleBannerStates = map;
            this.tipBoardNotPurchasedBundleBannerStates = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BundleBannerContent copy$default(BundleBannerContent bundleBannerContent, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                map = bundleBannerContent.tipBoardPurchasedBundleBannerStates;
            }
            if ((i & 2) != 0) {
                map2 = bundleBannerContent.tipBoardNotPurchasedBundleBannerStates;
            }
            return bundleBannerContent.copy(map, map2);
        }

        @NotNull
        public final Map<String, TipBoardBundleBannerData> component1() {
            return this.tipBoardPurchasedBundleBannerStates;
        }

        @NotNull
        public final Map<String, TipBoardBundleBannerData> component2() {
            return this.tipBoardNotPurchasedBundleBannerStates;
        }

        @NotNull
        public final BundleBannerContent copy(@NotNull Map<String, TipBoardBundleBannerData> tipBoardPurchasedBundleBannerStates, @NotNull Map<String, TipBoardBundleBannerData> tipBoardNotPurchasedBundleBannerStates) {
            Intrinsics.checkNotNullParameter(tipBoardPurchasedBundleBannerStates, "tipBoardPurchasedBundleBannerStates");
            Intrinsics.checkNotNullParameter(tipBoardNotPurchasedBundleBannerStates, "tipBoardNotPurchasedBundleBannerStates");
            return new BundleBannerContent(tipBoardPurchasedBundleBannerStates, tipBoardNotPurchasedBundleBannerStates);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleBannerContent)) {
                return false;
            }
            BundleBannerContent bundleBannerContent = (BundleBannerContent) other;
            return Intrinsics.areEqual(this.tipBoardPurchasedBundleBannerStates, bundleBannerContent.tipBoardPurchasedBundleBannerStates) && Intrinsics.areEqual(this.tipBoardNotPurchasedBundleBannerStates, bundleBannerContent.tipBoardNotPurchasedBundleBannerStates);
        }

        @NotNull
        public final Map<String, TipBoardBundleBannerData> getTipBoardNotPurchasedBundleBannerStates() {
            return this.tipBoardNotPurchasedBundleBannerStates;
        }

        @NotNull
        public final Map<String, TipBoardBundleBannerData> getTipBoardPurchasedBundleBannerStates() {
            return this.tipBoardPurchasedBundleBannerStates;
        }

        public int hashCode() {
            return (this.tipBoardPurchasedBundleBannerStates.hashCode() * 31) + this.tipBoardNotPurchasedBundleBannerStates.hashCode();
        }

        @NotNull
        public String toString() {
            return "BundleBannerContent(tipBoardPurchasedBundleBannerStates=" + this.tipBoardPurchasedBundleBannerStates + ", tipBoardNotPurchasedBundleBannerStates=" + this.tipBoardNotPurchasedBundleBannerStates + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CommonCtaBundleContent;", "", "audioTales", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "photoPassLenses", "photoPassPhotos", "redeem", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;)V", "getAudioTales", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "getPhotoPassLenses", "getPhotoPassPhotos", "getRedeem", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CommonCtaBundleContent {

        @Nullable
        private final TipBoardBundleBannerData audioTales;

        @Nullable
        private final TipBoardBundleBannerData photoPassLenses;

        @Nullable
        private final TipBoardBundleBannerData photoPassPhotos;

        @Nullable
        private final TipBoardBundleBannerData redeem;

        public CommonCtaBundleContent(@Nullable TipBoardBundleBannerData tipBoardBundleBannerData, @Nullable TipBoardBundleBannerData tipBoardBundleBannerData2, @Nullable TipBoardBundleBannerData tipBoardBundleBannerData3, @Nullable TipBoardBundleBannerData tipBoardBundleBannerData4) {
            this.audioTales = tipBoardBundleBannerData;
            this.photoPassLenses = tipBoardBundleBannerData2;
            this.photoPassPhotos = tipBoardBundleBannerData3;
            this.redeem = tipBoardBundleBannerData4;
        }

        public static /* synthetic */ CommonCtaBundleContent copy$default(CommonCtaBundleContent commonCtaBundleContent, TipBoardBundleBannerData tipBoardBundleBannerData, TipBoardBundleBannerData tipBoardBundleBannerData2, TipBoardBundleBannerData tipBoardBundleBannerData3, TipBoardBundleBannerData tipBoardBundleBannerData4, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardBundleBannerData = commonCtaBundleContent.audioTales;
            }
            if ((i & 2) != 0) {
                tipBoardBundleBannerData2 = commonCtaBundleContent.photoPassLenses;
            }
            if ((i & 4) != 0) {
                tipBoardBundleBannerData3 = commonCtaBundleContent.photoPassPhotos;
            }
            if ((i & 8) != 0) {
                tipBoardBundleBannerData4 = commonCtaBundleContent.redeem;
            }
            return commonCtaBundleContent.copy(tipBoardBundleBannerData, tipBoardBundleBannerData2, tipBoardBundleBannerData3, tipBoardBundleBannerData4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardBundleBannerData getAudioTales() {
            return this.audioTales;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TipBoardBundleBannerData getPhotoPassLenses() {
            return this.photoPassLenses;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TipBoardBundleBannerData getPhotoPassPhotos() {
            return this.photoPassPhotos;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TipBoardBundleBannerData getRedeem() {
            return this.redeem;
        }

        @NotNull
        public final CommonCtaBundleContent copy(@Nullable TipBoardBundleBannerData audioTales, @Nullable TipBoardBundleBannerData photoPassLenses, @Nullable TipBoardBundleBannerData photoPassPhotos, @Nullable TipBoardBundleBannerData redeem) {
            return new CommonCtaBundleContent(audioTales, photoPassLenses, photoPassPhotos, redeem);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommonCtaBundleContent)) {
                return false;
            }
            CommonCtaBundleContent commonCtaBundleContent = (CommonCtaBundleContent) other;
            return Intrinsics.areEqual(this.audioTales, commonCtaBundleContent.audioTales) && Intrinsics.areEqual(this.photoPassLenses, commonCtaBundleContent.photoPassLenses) && Intrinsics.areEqual(this.photoPassPhotos, commonCtaBundleContent.photoPassPhotos) && Intrinsics.areEqual(this.redeem, commonCtaBundleContent.redeem);
        }

        @Nullable
        public final TipBoardBundleBannerData getAudioTales() {
            return this.audioTales;
        }

        @Nullable
        public final TipBoardBundleBannerData getPhotoPassLenses() {
            return this.photoPassLenses;
        }

        @Nullable
        public final TipBoardBundleBannerData getPhotoPassPhotos() {
            return this.photoPassPhotos;
        }

        @Nullable
        public final TipBoardBundleBannerData getRedeem() {
            return this.redeem;
        }

        public int hashCode() {
            TipBoardBundleBannerData tipBoardBundleBannerData = this.audioTales;
            int iHashCode = (tipBoardBundleBannerData == null ? 0 : tipBoardBundleBannerData.hashCode()) * 31;
            TipBoardBundleBannerData tipBoardBundleBannerData2 = this.photoPassLenses;
            int iHashCode2 = (iHashCode + (tipBoardBundleBannerData2 == null ? 0 : tipBoardBundleBannerData2.hashCode())) * 31;
            TipBoardBundleBannerData tipBoardBundleBannerData3 = this.photoPassPhotos;
            int iHashCode3 = (iHashCode2 + (tipBoardBundleBannerData3 == null ? 0 : tipBoardBundleBannerData3.hashCode())) * 31;
            TipBoardBundleBannerData tipBoardBundleBannerData4 = this.redeem;
            return iHashCode3 + (tipBoardBundleBannerData4 != null ? tipBoardBundleBannerData4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommonCtaBundleContent(audioTales=" + this.audioTales + ", photoPassLenses=" + this.photoPassLenses + ", photoPassPhotos=" + this.photoPassPhotos + ", redeem=" + this.redeem + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaMultiPassBundleContent;", "", "purchaseAnother", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "modify", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;)V", "getPurchaseAnother", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "getModify", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CtaMultiPassBundleContent {

        @Nullable
        private final TipBoardBundleBannerData modify;

        @Nullable
        private final TipBoardBundleBannerData purchaseAnother;

        public CtaMultiPassBundleContent(@Nullable TipBoardBundleBannerData tipBoardBundleBannerData, @Nullable TipBoardBundleBannerData tipBoardBundleBannerData2) {
            this.purchaseAnother = tipBoardBundleBannerData;
            this.modify = tipBoardBundleBannerData2;
        }

        public static /* synthetic */ CtaMultiPassBundleContent copy$default(CtaMultiPassBundleContent ctaMultiPassBundleContent, TipBoardBundleBannerData tipBoardBundleBannerData, TipBoardBundleBannerData tipBoardBundleBannerData2, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardBundleBannerData = ctaMultiPassBundleContent.purchaseAnother;
            }
            if ((i & 2) != 0) {
                tipBoardBundleBannerData2 = ctaMultiPassBundleContent.modify;
            }
            return ctaMultiPassBundleContent.copy(tipBoardBundleBannerData, tipBoardBundleBannerData2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardBundleBannerData getPurchaseAnother() {
            return this.purchaseAnother;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TipBoardBundleBannerData getModify() {
            return this.modify;
        }

        @NotNull
        public final CtaMultiPassBundleContent copy(@Nullable TipBoardBundleBannerData purchaseAnother, @Nullable TipBoardBundleBannerData modify) {
            return new CtaMultiPassBundleContent(purchaseAnother, modify);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CtaMultiPassBundleContent)) {
                return false;
            }
            CtaMultiPassBundleContent ctaMultiPassBundleContent = (CtaMultiPassBundleContent) other;
            return Intrinsics.areEqual(this.purchaseAnother, ctaMultiPassBundleContent.purchaseAnother) && Intrinsics.areEqual(this.modify, ctaMultiPassBundleContent.modify);
        }

        @Nullable
        public final TipBoardBundleBannerData getModify() {
            return this.modify;
        }

        @Nullable
        public final TipBoardBundleBannerData getPurchaseAnother() {
            return this.purchaseAnother;
        }

        public int hashCode() {
            TipBoardBundleBannerData tipBoardBundleBannerData = this.purchaseAnother;
            int iHashCode = (tipBoardBundleBannerData == null ? 0 : tipBoardBundleBannerData.hashCode()) * 31;
            TipBoardBundleBannerData tipBoardBundleBannerData2 = this.modify;
            return iHashCode + (tipBoardBundleBannerData2 != null ? tipBoardBundleBannerData2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CtaMultiPassBundleContent(purchaseAnother=" + this.purchaseAnother + ", modify=" + this.modify + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaPremiumBundleContent;", "", "showParty", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "showExperience", "changeDatePark", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;)V", "getShowParty", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "getShowExperience", "getChangeDatePark", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CtaPremiumBundleContent {

        @Nullable
        private final TipBoardBundleBannerData changeDatePark;

        @Nullable
        private final TipBoardBundleBannerData showExperience;

        @Nullable
        private final TipBoardBundleBannerData showParty;

        public CtaPremiumBundleContent(@Nullable TipBoardBundleBannerData tipBoardBundleBannerData, @Nullable TipBoardBundleBannerData tipBoardBundleBannerData2, @Nullable TipBoardBundleBannerData tipBoardBundleBannerData3) {
            this.showParty = tipBoardBundleBannerData;
            this.showExperience = tipBoardBundleBannerData2;
            this.changeDatePark = tipBoardBundleBannerData3;
        }

        public static /* synthetic */ CtaPremiumBundleContent copy$default(CtaPremiumBundleContent ctaPremiumBundleContent, TipBoardBundleBannerData tipBoardBundleBannerData, TipBoardBundleBannerData tipBoardBundleBannerData2, TipBoardBundleBannerData tipBoardBundleBannerData3, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardBundleBannerData = ctaPremiumBundleContent.showParty;
            }
            if ((i & 2) != 0) {
                tipBoardBundleBannerData2 = ctaPremiumBundleContent.showExperience;
            }
            if ((i & 4) != 0) {
                tipBoardBundleBannerData3 = ctaPremiumBundleContent.changeDatePark;
            }
            return ctaPremiumBundleContent.copy(tipBoardBundleBannerData, tipBoardBundleBannerData2, tipBoardBundleBannerData3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardBundleBannerData getShowParty() {
            return this.showParty;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TipBoardBundleBannerData getShowExperience() {
            return this.showExperience;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TipBoardBundleBannerData getChangeDatePark() {
            return this.changeDatePark;
        }

        @NotNull
        public final CtaPremiumBundleContent copy(@Nullable TipBoardBundleBannerData showParty, @Nullable TipBoardBundleBannerData showExperience, @Nullable TipBoardBundleBannerData changeDatePark) {
            return new CtaPremiumBundleContent(showParty, showExperience, changeDatePark);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CtaPremiumBundleContent)) {
                return false;
            }
            CtaPremiumBundleContent ctaPremiumBundleContent = (CtaPremiumBundleContent) other;
            return Intrinsics.areEqual(this.showParty, ctaPremiumBundleContent.showParty) && Intrinsics.areEqual(this.showExperience, ctaPremiumBundleContent.showExperience) && Intrinsics.areEqual(this.changeDatePark, ctaPremiumBundleContent.changeDatePark);
        }

        @Nullable
        public final TipBoardBundleBannerData getChangeDatePark() {
            return this.changeDatePark;
        }

        @Nullable
        public final TipBoardBundleBannerData getShowExperience() {
            return this.showExperience;
        }

        @Nullable
        public final TipBoardBundleBannerData getShowParty() {
            return this.showParty;
        }

        public int hashCode() {
            TipBoardBundleBannerData tipBoardBundleBannerData = this.showParty;
            int iHashCode = (tipBoardBundleBannerData == null ? 0 : tipBoardBundleBannerData.hashCode()) * 31;
            TipBoardBundleBannerData tipBoardBundleBannerData2 = this.showExperience;
            int iHashCode2 = (iHashCode + (tipBoardBundleBannerData2 == null ? 0 : tipBoardBundleBannerData2.hashCode())) * 31;
            TipBoardBundleBannerData tipBoardBundleBannerData3 = this.changeDatePark;
            return iHashCode2 + (tipBoardBundleBannerData3 != null ? tipBoardBundleBannerData3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CtaPremiumBundleContent(showParty=" + this.showParty + ", showExperience=" + this.showExperience + ", changeDatePark=" + this.changeDatePark + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupContent;", "", "tabTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "preferredSectionHeader", "moreSectionHeader", "unavailableSectionHeader", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTabTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPreferredSectionHeader", "getMoreSectionHeader", "getUnavailableSectionHeader", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EntitlementOfferGroupContent {

        @NotNull
        private final TextWithAccessibility moreSectionHeader;

        @NotNull
        private final TextWithAccessibility preferredSectionHeader;

        @NotNull
        private final TextWithAccessibility tabTitle;

        @NotNull
        private final TextWithAccessibility unavailableSectionHeader;

        public EntitlementOfferGroupContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "tabTitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "preferredSectionHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "moreSectionHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "unavailableSectionHeader");
            this.tabTitle = textWithAccessibility;
            this.preferredSectionHeader = textWithAccessibility2;
            this.moreSectionHeader = textWithAccessibility3;
            this.unavailableSectionHeader = textWithAccessibility4;
        }

        public static /* synthetic */ EntitlementOfferGroupContent copy$default(EntitlementOfferGroupContent entitlementOfferGroupContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = entitlementOfferGroupContent.tabTitle;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = entitlementOfferGroupContent.preferredSectionHeader;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = entitlementOfferGroupContent.moreSectionHeader;
            }
            if ((i & 8) != 0) {
                textWithAccessibility4 = entitlementOfferGroupContent.unavailableSectionHeader;
            }
            return entitlementOfferGroupContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTabTitle() {
            return this.tabTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getPreferredSectionHeader() {
            return this.preferredSectionHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getMoreSectionHeader() {
            return this.moreSectionHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getUnavailableSectionHeader() {
            return this.unavailableSectionHeader;
        }

        @NotNull
        public final EntitlementOfferGroupContent copy(@NotNull TextWithAccessibility tabTitle, @NotNull TextWithAccessibility preferredSectionHeader, @NotNull TextWithAccessibility moreSectionHeader, @NotNull TextWithAccessibility unavailableSectionHeader) {
            Intrinsics.checkNotNullParameter(tabTitle, "tabTitle");
            Intrinsics.checkNotNullParameter(preferredSectionHeader, "preferredSectionHeader");
            Intrinsics.checkNotNullParameter(moreSectionHeader, "moreSectionHeader");
            Intrinsics.checkNotNullParameter(unavailableSectionHeader, "unavailableSectionHeader");
            return new EntitlementOfferGroupContent(tabTitle, preferredSectionHeader, moreSectionHeader, unavailableSectionHeader);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementOfferGroupContent)) {
                return false;
            }
            EntitlementOfferGroupContent entitlementOfferGroupContent = (EntitlementOfferGroupContent) other;
            return Intrinsics.areEqual(this.tabTitle, entitlementOfferGroupContent.tabTitle) && Intrinsics.areEqual(this.preferredSectionHeader, entitlementOfferGroupContent.preferredSectionHeader) && Intrinsics.areEqual(this.moreSectionHeader, entitlementOfferGroupContent.moreSectionHeader) && Intrinsics.areEqual(this.unavailableSectionHeader, entitlementOfferGroupContent.unavailableSectionHeader);
        }

        @NotNull
        public final TextWithAccessibility getMoreSectionHeader() {
            return this.moreSectionHeader;
        }

        @NotNull
        public final TextWithAccessibility getPreferredSectionHeader() {
            return this.preferredSectionHeader;
        }

        @NotNull
        public final TextWithAccessibility getTabTitle() {
            return this.tabTitle;
        }

        @NotNull
        public final TextWithAccessibility getUnavailableSectionHeader() {
            return this.unavailableSectionHeader;
        }

        public int hashCode() {
            return (((((this.tabTitle.hashCode() * 31) + this.preferredSectionHeader.hashCode()) * 31) + this.moreSectionHeader.hashCode()) * 31) + this.unavailableSectionHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "EntitlementOfferGroupContent(tabTitle=" + this.tabTitle + ", preferredSectionHeader=" + this.preferredSectionHeader + ", moreSectionHeader=" + this.moreSectionHeader + ", unavailableSectionHeader=" + this.unavailableSectionHeader + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupsContent;", "", "experiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupContent;", "dining", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupContent;)V", "getExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementOfferGroupContent;", "getDining", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EntitlementOfferGroupsContent {

        @NotNull
        private final EntitlementOfferGroupContent dining;

        @NotNull
        private final EntitlementOfferGroupContent experiences;

        public EntitlementOfferGroupsContent(@NotNull EntitlementOfferGroupContent entitlementOfferGroupContent, @NotNull EntitlementOfferGroupContent entitlementOfferGroupContent2) {
            Intrinsics.checkNotNullParameter(entitlementOfferGroupContent, "experiences");
            Intrinsics.checkNotNullParameter(entitlementOfferGroupContent2, "dining");
            this.experiences = entitlementOfferGroupContent;
            this.dining = entitlementOfferGroupContent2;
        }

        public static /* synthetic */ EntitlementOfferGroupsContent copy$default(EntitlementOfferGroupsContent entitlementOfferGroupsContent, EntitlementOfferGroupContent entitlementOfferGroupContent, EntitlementOfferGroupContent entitlementOfferGroupContent2, int i, Object obj) {
            if ((i & 1) != 0) {
                entitlementOfferGroupContent = entitlementOfferGroupsContent.experiences;
            }
            if ((i & 2) != 0) {
                entitlementOfferGroupContent2 = entitlementOfferGroupsContent.dining;
            }
            return entitlementOfferGroupsContent.copy(entitlementOfferGroupContent, entitlementOfferGroupContent2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EntitlementOfferGroupContent getExperiences() {
            return this.experiences;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EntitlementOfferGroupContent getDining() {
            return this.dining;
        }

        @NotNull
        public final EntitlementOfferGroupsContent copy(@NotNull EntitlementOfferGroupContent experiences, @NotNull EntitlementOfferGroupContent dining) {
            Intrinsics.checkNotNullParameter(experiences, "experiences");
            Intrinsics.checkNotNullParameter(dining, "dining");
            return new EntitlementOfferGroupsContent(experiences, dining);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementOfferGroupsContent)) {
                return false;
            }
            EntitlementOfferGroupsContent entitlementOfferGroupsContent = (EntitlementOfferGroupsContent) other;
            return Intrinsics.areEqual(this.experiences, entitlementOfferGroupsContent.experiences) && Intrinsics.areEqual(this.dining, entitlementOfferGroupsContent.dining);
        }

        @NotNull
        public final EntitlementOfferGroupContent getDining() {
            return this.dining;
        }

        @NotNull
        public final EntitlementOfferGroupContent getExperiences() {
            return this.experiences;
        }

        public int hashCode() {
            return (this.experiences.hashCode() * 31) + this.dining.hashCode();
        }

        @NotNull
        public String toString() {
            return "EntitlementOfferGroupsContent(experiences=" + this.experiences + ", dining=" + this.dining + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$EntitlementStates;", "", "<init>", "()V", EntitlementStates.VIRTUAL_QUEUE, "", EntitlementStates.EA, "FLEX", EntitlementStates.WALK_UP, EntitlementStates.MOBILE_ORDER, EntitlementStates.RESERVATION, "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EntitlementStates {

        @NotNull
        public static final String EA = "EA";

        @NotNull
        public static final String FLEX = "FLEX";

        @NotNull
        public static final EntitlementStates INSTANCE = new EntitlementStates();

        @NotNull
        public static final String MOBILE_ORDER = "MOBILE_ORDER";

        @NotNull
        public static final String RESERVATION = "RESERVATION";

        @NotNull
        public static final String VIRTUAL_QUEUE = "VIRTUAL_QUEUE";

        @NotNull
        public static final String WALK_UP = "WALK_UP";

        private EntitlementStates() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$LLEntranceBanner;", "", "backgroundImage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BackgroundImageContent;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BackgroundImageContent;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getBackgroundImage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BackgroundImageContent;", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LLEntranceBanner {

        @NotNull
        private final BackgroundImageContent backgroundImage;

        @Nullable
        private final MAAssetType icon;

        @NotNull
        private final TextWithAccessibility title;

        public LLEntranceBanner(@NotNull BackgroundImageContent backgroundImageContent, @Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(backgroundImageContent, "backgroundImage");
            Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
            this.backgroundImage = backgroundImageContent;
            this.icon = mAAssetType;
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ LLEntranceBanner copy$default(LLEntranceBanner lLEntranceBanner, BackgroundImageContent backgroundImageContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                backgroundImageContent = lLEntranceBanner.backgroundImage;
            }
            if ((i & 2) != 0) {
                mAAssetType = lLEntranceBanner.icon;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = lLEntranceBanner.title;
            }
            return lLEntranceBanner.copy(backgroundImageContent, mAAssetType, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BackgroundImageContent getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final LLEntranceBanner copy(@NotNull BackgroundImageContent backgroundImage, @Nullable MAAssetType icon, @NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            return new LLEntranceBanner(backgroundImage, icon, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LLEntranceBanner)) {
                return false;
            }
            LLEntranceBanner lLEntranceBanner = (LLEntranceBanner) other;
            return Intrinsics.areEqual(this.backgroundImage, lLEntranceBanner.backgroundImage) && Intrinsics.areEqual(this.icon, lLEntranceBanner.icon) && Intrinsics.areEqual(this.title, lLEntranceBanner.title);
        }

        @NotNull
        public final BackgroundImageContent getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.backgroundImage.hashCode() * 31;
            MAAssetType mAAssetType = this.icon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "LLEntranceBanner(backgroundImage=" + this.backgroundImage + ", icon=" + this.icon + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$LocationStates;", "", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "GENIE_ONBOARDED", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum LocationStates {
        GENIE_ONBOARDED("GENIE_ONBOARDED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        LocationStates(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<LocationStates> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "", "linkText", "", "stateText", "accessibility", "enhancedStateText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinkText", "()Ljava/lang/String;", "getStateText", "getAccessibility", "getEnhancedStateText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OfferButtonStateContent {

        @NotNull
        private final String accessibility;

        @NotNull
        private final String enhancedStateText;

        @NotNull
        private final String linkText;

        @NotNull
        private final String stateText;

        public OfferButtonStateContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "linkText");
            Intrinsics.checkNotNullParameter(str2, "stateText");
            Intrinsics.checkNotNullParameter(str3, "accessibility");
            Intrinsics.checkNotNullParameter(str4, "enhancedStateText");
            this.linkText = str;
            this.stateText = str2;
            this.accessibility = str3;
            this.enhancedStateText = str4;
        }

        public static /* synthetic */ OfferButtonStateContent copy$default(OfferButtonStateContent offerButtonStateContent, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = offerButtonStateContent.linkText;
            }
            if ((i & 2) != 0) {
                str2 = offerButtonStateContent.stateText;
            }
            if ((i & 4) != 0) {
                str3 = offerButtonStateContent.accessibility;
            }
            if ((i & 8) != 0) {
                str4 = offerButtonStateContent.enhancedStateText;
            }
            return offerButtonStateContent.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateText() {
            return this.stateText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEnhancedStateText() {
            return this.enhancedStateText;
        }

        @NotNull
        public final OfferButtonStateContent copy(@NotNull String linkText, @NotNull String stateText, @NotNull String accessibility, @NotNull String enhancedStateText) {
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(stateText, "stateText");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(enhancedStateText, "enhancedStateText");
            return new OfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferButtonStateContent)) {
                return false;
            }
            OfferButtonStateContent offerButtonStateContent = (OfferButtonStateContent) other;
            return Intrinsics.areEqual(this.linkText, offerButtonStateContent.linkText) && Intrinsics.areEqual(this.stateText, offerButtonStateContent.stateText) && Intrinsics.areEqual(this.accessibility, offerButtonStateContent.accessibility) && Intrinsics.areEqual(this.enhancedStateText, offerButtonStateContent.enhancedStateText);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final String getEnhancedStateText() {
            return this.enhancedStateText;
        }

        @NotNull
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        public final String getStateText() {
            return this.stateText;
        }

        public int hashCode() {
            return (((((this.linkText.hashCode() * 31) + this.stateText.hashCode()) * 31) + this.accessibility.hashCode()) * 31) + this.enhancedStateText.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferButtonStateContent(linkText=" + this.linkText + ", stateText=" + this.stateText + ", accessibility=" + this.accessibility + ", enhancedStateText=" + this.enhancedStateText + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionBannerContent;", "", "staticBannerRightCaret", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "staticBannerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "staticBannerTextColor", "", "staticGeniePlusImage", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getStaticBannerRightCaret", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStaticBannerText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStaticBannerTextColor", "()Ljava/lang/String;", "getStaticGeniePlusImage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionBannerContent {

        @Nullable
        private final MAAssetType staticBannerRightCaret;

        @NotNull
        private final TextWithAccessibility staticBannerText;

        @NotNull
        private final String staticBannerTextColor;

        @Nullable
        private final MAAssetType staticGeniePlusImage;

        public OrionBannerContent(@Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @Nullable MAAssetType mAAssetType2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "staticBannerText");
            Intrinsics.checkNotNullParameter(str, "staticBannerTextColor");
            this.staticBannerRightCaret = mAAssetType;
            this.staticBannerText = textWithAccessibility;
            this.staticBannerTextColor = str;
            this.staticGeniePlusImage = mAAssetType2;
        }

        public static /* synthetic */ OrionBannerContent copy$default(OrionBannerContent orionBannerContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, String str, MAAssetType mAAssetType2, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionBannerContent.staticBannerRightCaret;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionBannerContent.staticBannerText;
            }
            if ((i & 4) != 0) {
                str = orionBannerContent.staticBannerTextColor;
            }
            if ((i & 8) != 0) {
                mAAssetType2 = orionBannerContent.staticGeniePlusImage;
            }
            return orionBannerContent.copy(mAAssetType, textWithAccessibility, str, mAAssetType2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getStaticBannerRightCaret() {
            return this.staticBannerRightCaret;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getStaticBannerText() {
            return this.staticBannerText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStaticBannerTextColor() {
            return this.staticBannerTextColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getStaticGeniePlusImage() {
            return this.staticGeniePlusImage;
        }

        @NotNull
        public final OrionBannerContent copy(@Nullable MAAssetType staticBannerRightCaret, @NotNull TextWithAccessibility staticBannerText, @NotNull String staticBannerTextColor, @Nullable MAAssetType staticGeniePlusImage) {
            Intrinsics.checkNotNullParameter(staticBannerText, "staticBannerText");
            Intrinsics.checkNotNullParameter(staticBannerTextColor, "staticBannerTextColor");
            return new OrionBannerContent(staticBannerRightCaret, staticBannerText, staticBannerTextColor, staticGeniePlusImage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionBannerContent)) {
                return false;
            }
            OrionBannerContent orionBannerContent = (OrionBannerContent) other;
            return Intrinsics.areEqual(this.staticBannerRightCaret, orionBannerContent.staticBannerRightCaret) && Intrinsics.areEqual(this.staticBannerText, orionBannerContent.staticBannerText) && Intrinsics.areEqual(this.staticBannerTextColor, orionBannerContent.staticBannerTextColor) && Intrinsics.areEqual(this.staticGeniePlusImage, orionBannerContent.staticGeniePlusImage);
        }

        @Nullable
        public final MAAssetType getStaticBannerRightCaret() {
            return this.staticBannerRightCaret;
        }

        @NotNull
        public final TextWithAccessibility getStaticBannerText() {
            return this.staticBannerText;
        }

        @NotNull
        public final String getStaticBannerTextColor() {
            return this.staticBannerTextColor;
        }

        @Nullable
        public final MAAssetType getStaticGeniePlusImage() {
            return this.staticGeniePlusImage;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.staticBannerRightCaret;
            int iHashCode = (((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.staticBannerText.hashCode()) * 31) + this.staticBannerTextColor.hashCode()) * 31;
            MAAssetType mAAssetType2 = this.staticGeniePlusImage;
            return iHashCode + (mAAssetType2 != null ? mAAssetType2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionBannerContent(staticBannerRightCaret=" + this.staticBannerRightCaret + ", staticBannerText=" + this.staticBannerText + ", staticBannerTextColor=" + this.staticBannerTextColor + ", staticGeniePlusImage=" + this.staticGeniePlusImage + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionDineReservationOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionDineReservationOfferContent {

        @NotNull
        public static final String AT_CAPACITY_KEY = "AT_CAPACITY";

        @NotNull
        public static final String AVAILABLE_NOT_ONBOARDED_KEY = "AVAILABLE_NOT_ONBOARDED";

        @NotNull
        public static final String AVAILABLE_ONBOARDED_KEY = "AVAILABLE_ONBOARDED";

        @NotNull
        public static final String BOOKED = "BOOKED";

        @NotNull
        public static final String UNAVAILABLE = "UNAVAILABLE";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionDineReservationOfferContent(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionDineReservationOfferContent copy$default(OrionDineReservationOfferContent orionDineReservationOfferContent, String str, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionDineReservationOfferContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionDineReservationOfferContent.productIcon;
            }
            if ((i & 4) != 0) {
                map = orionDineReservationOfferContent.states;
            }
            return orionDineReservationOfferContent.copy(str, mAAssetType, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component3() {
            return this.states;
        }

        @NotNull
        public final OrionDineReservationOfferContent copy(@NotNull String title, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionDineReservationOfferContent(title, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionDineReservationOfferContent)) {
                return false;
            }
            OrionDineReservationOfferContent orionDineReservationOfferContent = (OrionDineReservationOfferContent) other;
            return Intrinsics.areEqual(this.title, orionDineReservationOfferContent.title) && Intrinsics.areEqual(this.productIcon, orionDineReservationOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionDineReservationOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionDineReservationOfferContent(title=" + this.title + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionEaOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionEaOfferContent {

        @NotNull
        public static final String AVAILABLE_KEY = "AVAILABLE";

        @NotNull
        public static final String BOOKED_KEY = "BOOKED";

        @NotNull
        public static final String MODIFICATION_KEY = "MODIFICATION";

        @NotNull
        public static final String UNAVAILABLE_KEY = "UNAVAILABLE";

        @NotNull
        public static final String UNAVAILABLE_RESORT_GUEST_KEY = "UNAVAILABLE_RESORT_GUEST";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionEaOfferContent(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionEaOfferContent copy$default(OrionEaOfferContent orionEaOfferContent, String str, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionEaOfferContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionEaOfferContent.productIcon;
            }
            if ((i & 4) != 0) {
                map = orionEaOfferContent.states;
            }
            return orionEaOfferContent.copy(str, mAAssetType, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component3() {
            return this.states;
        }

        @NotNull
        public final OrionEaOfferContent copy(@NotNull String title, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionEaOfferContent(title, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionEaOfferContent)) {
                return false;
            }
            OrionEaOfferContent orionEaOfferContent = (OrionEaOfferContent) other;
            return Intrinsics.areEqual(this.title, orionEaOfferContent.title) && Intrinsics.areEqual(this.productIcon, orionEaOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionEaOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionEaOfferContent(title=" + this.title + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoaderContent;", "", "description", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "accessibilityAnnouncement", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAccessibilityAnnouncement", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionExperienceLoaderContent {

        @NotNull
        private final String accessibilityAnnouncement;

        @NotNull
        private final TextWithAccessibility description;

        public OrionExperienceLoaderContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "description");
            Intrinsics.checkNotNullParameter(str, "accessibilityAnnouncement");
            this.description = textWithAccessibility;
            this.accessibilityAnnouncement = str;
        }

        public static /* synthetic */ OrionExperienceLoaderContent copy$default(OrionExperienceLoaderContent orionExperienceLoaderContent, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionExperienceLoaderContent.description;
            }
            if ((i & 2) != 0) {
                str = orionExperienceLoaderContent.accessibilityAnnouncement;
            }
            return orionExperienceLoaderContent.copy(textWithAccessibility, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibilityAnnouncement() {
            return this.accessibilityAnnouncement;
        }

        @NotNull
        public final OrionExperienceLoaderContent copy(@NotNull TextWithAccessibility description, @NotNull String accessibilityAnnouncement) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(accessibilityAnnouncement, "accessibilityAnnouncement");
            return new OrionExperienceLoaderContent(description, accessibilityAnnouncement);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionExperienceLoaderContent)) {
                return false;
            }
            OrionExperienceLoaderContent orionExperienceLoaderContent = (OrionExperienceLoaderContent) other;
            return Intrinsics.areEqual(this.description, orionExperienceLoaderContent.description) && Intrinsics.areEqual(this.accessibilityAnnouncement, orionExperienceLoaderContent.accessibilityAnnouncement);
        }

        @NotNull
        public final String getAccessibilityAnnouncement() {
            return this.accessibilityAnnouncement;
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        public int hashCode() {
            return (this.description.hashCode() * 31) + this.accessibilityAnnouncement.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionExperienceLoaderContent(description=" + this.description + ", accessibilityAnnouncement=" + this.accessibilityAnnouncement + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionExperienceLoadingErrorContent;", "", "assetId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "retryLink", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAssetId", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getRetryLink", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionExperienceLoadingErrorContent {

        @NotNull
        private final MAAssetType assetId;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility retryLink;

        @NotNull
        private final TextWithAccessibility title;

        public OrionExperienceLoadingErrorContent(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(mAAssetType, "assetId");
            Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "retryLink");
            this.assetId = mAAssetType;
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.retryLink = textWithAccessibility3;
        }

        public static /* synthetic */ OrionExperienceLoadingErrorContent copy$default(OrionExperienceLoadingErrorContent orionExperienceLoadingErrorContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionExperienceLoadingErrorContent.assetId;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionExperienceLoadingErrorContent.title;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = orionExperienceLoadingErrorContent.description;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = orionExperienceLoadingErrorContent.retryLink;
            }
            return orionExperienceLoadingErrorContent.copy(mAAssetType, textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getRetryLink() {
            return this.retryLink;
        }

        @NotNull
        public final OrionExperienceLoadingErrorContent copy(@NotNull MAAssetType assetId, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility retryLink) {
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(retryLink, "retryLink");
            return new OrionExperienceLoadingErrorContent(assetId, title, description, retryLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionExperienceLoadingErrorContent)) {
                return false;
            }
            OrionExperienceLoadingErrorContent orionExperienceLoadingErrorContent = (OrionExperienceLoadingErrorContent) other;
            return Intrinsics.areEqual(this.assetId, orionExperienceLoadingErrorContent.assetId) && Intrinsics.areEqual(this.title, orionExperienceLoadingErrorContent.title) && Intrinsics.areEqual(this.description, orionExperienceLoadingErrorContent.description) && Intrinsics.areEqual(this.retryLink, orionExperienceLoadingErrorContent.retryLink);
        }

        @NotNull
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getRetryLink() {
            return this.retryLink;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.assetId.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.retryLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionExperienceLoadingErrorContent(assetId=" + this.assetId + ", title=" + this.title + ", description=" + this.description + ", retryLink=" + this.retryLink + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionFlexOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexOfferContent {

        @NotNull
        public static final String AVAILABLE_KEY = "AVAILABLE";

        @NotNull
        public static final String BOOKED_KEY = "BOOKED";

        @NotNull
        public static final String MODIFICATION_KEY = "MODIFICATION";

        @NotNull
        public static final String UNAVAILABLE_KEY = "UNAVAILABLE";

        @NotNull
        public static final String UNAVAILABLE_RESORT_GUEST_KEY = "UNAVAILABLE_RESORT_GUEST";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionFlexOfferContent(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionFlexOfferContent copy$default(OrionFlexOfferContent orionFlexOfferContent, String str, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionFlexOfferContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionFlexOfferContent.productIcon;
            }
            if ((i & 4) != 0) {
                map = orionFlexOfferContent.states;
            }
            return orionFlexOfferContent.copy(str, mAAssetType, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component3() {
            return this.states;
        }

        @NotNull
        public final OrionFlexOfferContent copy(@NotNull String title, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionFlexOfferContent(title, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexOfferContent)) {
                return false;
            }
            OrionFlexOfferContent orionFlexOfferContent = (OrionFlexOfferContent) other;
            return Intrinsics.areEqual(this.title, orionFlexOfferContent.title) && Intrinsics.areEqual(this.productIcon, orionFlexOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionFlexOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexOfferContent(title=" + this.title + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionLightningLaneToggleContent;", "", "assetId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", TextBundle.TEXT_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAssetId", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionLightningLaneToggleContent {

        @Nullable
        private final MAAssetType assetId;

        @NotNull
        private final TextWithAccessibility text;

        public OrionLightningLaneToggleContent(@Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, TextBundle.TEXT_ENTRY);
            this.assetId = mAAssetType;
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ OrionLightningLaneToggleContent copy$default(OrionLightningLaneToggleContent orionLightningLaneToggleContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionLightningLaneToggleContent.assetId;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionLightningLaneToggleContent.text;
            }
            return orionLightningLaneToggleContent.copy(mAAssetType, textWithAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final OrionLightningLaneToggleContent copy(@Nullable MAAssetType assetId, @NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            return new OrionLightningLaneToggleContent(assetId, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionLightningLaneToggleContent)) {
                return false;
            }
            OrionLightningLaneToggleContent orionLightningLaneToggleContent = (OrionLightningLaneToggleContent) other;
            return Intrinsics.areEqual(this.assetId, orionLightningLaneToggleContent.assetId) && Intrinsics.areEqual(this.text, orionLightningLaneToggleContent.text);
        }

        @Nullable
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.assetId;
            return ((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionLightningLaneToggleContent(assetId=" + this.assetId + ", text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionMobileOrderOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionMobileOrderOfferContent {

        @NotNull
        public static final String AVAILABLE_KEY = "AVAILABLE";

        @NotNull
        public static final String BOOKED_KEY = "BOOKED";

        @NotNull
        public static final String UNAVAILABLE_KEY = "UNAVAILABLE";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionMobileOrderOfferContent(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionMobileOrderOfferContent copy$default(OrionMobileOrderOfferContent orionMobileOrderOfferContent, String str, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionMobileOrderOfferContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionMobileOrderOfferContent.productIcon;
            }
            if ((i & 4) != 0) {
                map = orionMobileOrderOfferContent.states;
            }
            return orionMobileOrderOfferContent.copy(str, mAAssetType, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component3() {
            return this.states;
        }

        @NotNull
        public final OrionMobileOrderOfferContent copy(@NotNull String title, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionMobileOrderOfferContent(title, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionMobileOrderOfferContent)) {
                return false;
            }
            OrionMobileOrderOfferContent orionMobileOrderOfferContent = (OrionMobileOrderOfferContent) other;
            return Intrinsics.areEqual(this.title, orionMobileOrderOfferContent.title) && Intrinsics.areEqual(this.productIcon, orionMobileOrderOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionMobileOrderOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionMobileOrderOfferContent(title=" + this.title + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "secondaryHeader", "secondaryHeaderNegative", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getSecondaryHeader", "getSecondaryHeaderNegative", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionNextShowOfferContent {

        @NotNull
        public static final String AVAILABLE = "AVAILABLE";

        @NotNull
        public static final String UNAVAILABLE = "UNAVAILABLE";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final String secondaryHeader;

        @NotNull
        private final String secondaryHeaderNegative;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionNextShowOfferContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(str2, "secondaryHeader");
            Intrinsics.checkNotNullParameter(str3, "secondaryHeaderNegative");
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.secondaryHeader = str2;
            this.secondaryHeaderNegative = str3;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionNextShowOfferContent copy$default(OrionNextShowOfferContent orionNextShowOfferContent, String str, String str2, String str3, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionNextShowOfferContent.title;
            }
            if ((i & 2) != 0) {
                str2 = orionNextShowOfferContent.secondaryHeader;
            }
            if ((i & 4) != 0) {
                str3 = orionNextShowOfferContent.secondaryHeaderNegative;
            }
            if ((i & 8) != 0) {
                mAAssetType = orionNextShowOfferContent.productIcon;
            }
            if ((i & 16) != 0) {
                map = orionNextShowOfferContent.states;
            }
            Map map2 = map;
            String str4 = str3;
            return orionNextShowOfferContent.copy(str, str2, str4, mAAssetType, map2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSecondaryHeader() {
            return this.secondaryHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSecondaryHeaderNegative() {
            return this.secondaryHeaderNegative;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component5() {
            return this.states;
        }

        @NotNull
        public final OrionNextShowOfferContent copy(@NotNull String title, @NotNull String secondaryHeader, @NotNull String secondaryHeaderNegative, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(secondaryHeader, "secondaryHeader");
            Intrinsics.checkNotNullParameter(secondaryHeaderNegative, "secondaryHeaderNegative");
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionNextShowOfferContent(title, secondaryHeader, secondaryHeaderNegative, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionNextShowOfferContent)) {
                return false;
            }
            OrionNextShowOfferContent orionNextShowOfferContent = (OrionNextShowOfferContent) other;
            return Intrinsics.areEqual(this.title, orionNextShowOfferContent.title) && Intrinsics.areEqual(this.secondaryHeader, orionNextShowOfferContent.secondaryHeader) && Intrinsics.areEqual(this.secondaryHeaderNegative, orionNextShowOfferContent.secondaryHeaderNegative) && Intrinsics.areEqual(this.productIcon, orionNextShowOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionNextShowOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final String getSecondaryHeader() {
            return this.secondaryHeader;
        }

        @NotNull
        public final String getSecondaryHeaderNegative() {
            return this.secondaryHeaderNegative;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.secondaryHeader.hashCode()) * 31) + this.secondaryHeaderNegative.hashCode()) * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionNextShowOfferContent(title=" + this.title + ", secondaryHeader=" + this.secondaryHeader + ", secondaryHeaderNegative=" + this.secondaryHeaderNegative + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionOnboardingSuggestionBoxContent;", "", MessageBundle.TITLE_ENTRY, "", "linkText", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getLinkText", "getAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionOnboardingSuggestionBoxContent {

        @NotNull
        private final String accessibility;

        @NotNull
        private final String linkText;

        @NotNull
        private final String title;

        public OrionOnboardingSuggestionBoxContent(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(str2, "linkText");
            Intrinsics.checkNotNullParameter(str3, "accessibility");
            this.title = str;
            this.linkText = str2;
            this.accessibility = str3;
        }

        public static /* synthetic */ OrionOnboardingSuggestionBoxContent copy$default(OrionOnboardingSuggestionBoxContent orionOnboardingSuggestionBoxContent, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionOnboardingSuggestionBoxContent.title;
            }
            if ((i & 2) != 0) {
                str2 = orionOnboardingSuggestionBoxContent.linkText;
            }
            if ((i & 4) != 0) {
                str3 = orionOnboardingSuggestionBoxContent.accessibility;
            }
            return orionOnboardingSuggestionBoxContent.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final OrionOnboardingSuggestionBoxContent copy(@NotNull String title, @NotNull String linkText, @NotNull String accessibility) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            return new OrionOnboardingSuggestionBoxContent(title, linkText, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionOnboardingSuggestionBoxContent)) {
                return false;
            }
            OrionOnboardingSuggestionBoxContent orionOnboardingSuggestionBoxContent = (OrionOnboardingSuggestionBoxContent) other;
            return Intrinsics.areEqual(this.title, orionOnboardingSuggestionBoxContent.title) && Intrinsics.areEqual(this.linkText, orionOnboardingSuggestionBoxContent.linkText) && Intrinsics.areEqual(this.accessibility, orionOnboardingSuggestionBoxContent.accessibility);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.linkText.hashCode()) * 31) + this.accessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionOnboardingSuggestionBoxContent(title=" + this.title + ", linkText=" + this.linkText + ", accessibility=" + this.accessibility + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionStandByOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionStandByOfferContent {

        @NotNull
        public static final String AVAILABLE = "AVAILABLE";

        @NotNull
        public static final String AVAILABLE_WAIT_TIME_SUPPRESSED = "AVAILABLE_WAIT_TIME_SUPPRESSED";

        @NotNull
        public static final String UNAVAILABLE = "UNAVAILABLE";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionStandByOfferContent(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionStandByOfferContent copy$default(OrionStandByOfferContent orionStandByOfferContent, String str, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionStandByOfferContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionStandByOfferContent.productIcon;
            }
            if ((i & 4) != 0) {
                map = orionStandByOfferContent.states;
            }
            return orionStandByOfferContent.copy(str, mAAssetType, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component3() {
            return this.states;
        }

        @NotNull
        public final OrionStandByOfferContent copy(@NotNull String title, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionStandByOfferContent(title, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionStandByOfferContent)) {
                return false;
            }
            OrionStandByOfferContent orionStandByOfferContent = (OrionStandByOfferContent) other;
            return Intrinsics.areEqual(this.title, orionStandByOfferContent.title) && Intrinsics.areEqual(this.productIcon, orionStandByOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionStandByOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionStandByOfferContent(title=" + this.title + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionVirtualQueueOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "getVqAvailableStateDisplayTimeUnit", "getVqBookedStateDisplayTimeUnit", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionVirtualQueueOfferContent {

        @NotNull
        public static final String AT_CAPACITY_KEY = "AT_CAPACITY";

        @NotNull
        public static final String AVAILABLE_KEY = "AVAILABLE";

        @NotNull
        public static final String AVAILABLE_MULTIPLE = "AVAILABLE_MULTIPLE";

        @NotNull
        public static final String AVAILABLE_WAIT_TIME_SUPPRESSED_KEY = "AVAILABLE_WAIT_TIME_SUPPRESSED";

        @NotNull
        public static final String BOOKED_KEY = "BOOKED";

        @NotNull
        public static final String BOOKED_WAIT_TIME_SUPPRESSED_KEY = "BOOKED_WAIT_TIME_SUPPRESSED";

        @NotNull
        public static final String ENROLLMENT_BEGINS_SOON = "ENROLLMENT_BEGINS_SOON";

        @NotNull
        public static final String NEXT_WINDOW_KEY = "NEXT_WINDOW";

        @NotNull
        public static final String NEXT_WINDOW_PRESELECTION_KEY = "NEXT_WINDOW_PRESELECTION";

        @NotNull
        public static final String UNAVAILABLE_KEY = "UNAVAILABLE";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionVirtualQueueOfferContent(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionVirtualQueueOfferContent copy$default(OrionVirtualQueueOfferContent orionVirtualQueueOfferContent, String str, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionVirtualQueueOfferContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionVirtualQueueOfferContent.productIcon;
            }
            if ((i & 4) != 0) {
                map = orionVirtualQueueOfferContent.states;
            }
            return orionVirtualQueueOfferContent.copy(str, mAAssetType, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component3() {
            return this.states;
        }

        @NotNull
        public final OrionVirtualQueueOfferContent copy(@NotNull String title, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionVirtualQueueOfferContent(title, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionVirtualQueueOfferContent)) {
                return false;
            }
            OrionVirtualQueueOfferContent orionVirtualQueueOfferContent = (OrionVirtualQueueOfferContent) other;
            return Intrinsics.areEqual(this.title, orionVirtualQueueOfferContent.title) && Intrinsics.areEqual(this.productIcon, orionVirtualQueueOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionVirtualQueueOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getVqAvailableStateDisplayTimeUnit() {
            String stateText;
            OfferButtonStateContent offerButtonStateContent = this.states.get("AVAILABLE");
            return (offerButtonStateContent == null || (stateText = offerButtonStateContent.getStateText()) == null) ? "" : stateText;
        }

        @NotNull
        public final String getVqBookedStateDisplayTimeUnit() {
            String stateText;
            OfferButtonStateContent offerButtonStateContent = this.states.get("BOOKED");
            return (offerButtonStateContent == null || (stateText = offerButtonStateContent.getStateText()) == null) ? "" : stateText;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionVirtualQueueOfferContent(title=" + this.title + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionWalkUpOfferContent;", "", MessageBundle.TITLE_ENTRY, "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OfferButtonStateContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionWalkUpOfferContent {

        @NotNull
        public static final String AVAILABLE_KEY = "AVAILABLE";

        @NotNull
        public static final String BOOKED_KEY = "BOOKED";

        @NotNull
        public static final String UNAVAILABLE_KEY = "UNAVAILABLE";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final Map<String, OfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionWalkUpOfferContent(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Map<String, OfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionWalkUpOfferContent copy$default(OrionWalkUpOfferContent orionWalkUpOfferContent, String str, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionWalkUpOfferContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionWalkUpOfferContent.productIcon;
            }
            if ((i & 4) != 0) {
                map = orionWalkUpOfferContent.states;
            }
            return orionWalkUpOfferContent.copy(str, mAAssetType, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> component3() {
            return this.states;
        }

        @NotNull
        public final OrionWalkUpOfferContent copy(@NotNull String title, @Nullable MAAssetType productIcon, @NotNull Map<String, OfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionWalkUpOfferContent(title, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionWalkUpOfferContent)) {
                return false;
            }
            OrionWalkUpOfferContent orionWalkUpOfferContent = (OrionWalkUpOfferContent) other;
            return Intrinsics.areEqual(this.title, orionWalkUpOfferContent.title) && Intrinsics.areEqual(this.productIcon, orionWalkUpOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionWalkUpOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, OfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionWalkUpOfferContent(title=" + this.title + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$PTRStates;", "", "<init>", "()V", PTRStates.REFRESHING, "", PTRStates.STAND_BY, "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PTRStates {

        @NotNull
        public static final PTRStates INSTANCE = new PTRStates();

        @NotNull
        public static final String REFRESHING = "REFRESHING";

        @NotNull
        public static final String STAND_BY = "STAND_BY";

        private PTRStates() {
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$ParksThemeConfigContent;", "", "parkSectionHeaderBackgroundDrawableSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "sectionHeaderBackgroundColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "tabTextColor", "<init>", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "getParkSectionHeaderBackgroundDrawableSpec", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "getSectionHeaderBackgroundColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getTabTextColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ParksThemeConfigContent {

        @NotNull
        private final MADrawableSpec parkSectionHeaderBackgroundDrawableSpec;

        @NotNull
        private final MAColorType sectionHeaderBackgroundColor;

        @NotNull
        private final MAColorType tabTextColor;

        public ParksThemeConfigContent(@NotNull MADrawableSpec mADrawableSpec, @NotNull MAColorType mAColorType, @NotNull MAColorType mAColorType2) {
            Intrinsics.checkNotNullParameter(mADrawableSpec, "parkSectionHeaderBackgroundDrawableSpec");
            Intrinsics.checkNotNullParameter(mAColorType, "sectionHeaderBackgroundColor");
            Intrinsics.checkNotNullParameter(mAColorType2, "tabTextColor");
            this.parkSectionHeaderBackgroundDrawableSpec = mADrawableSpec;
            this.sectionHeaderBackgroundColor = mAColorType;
            this.tabTextColor = mAColorType2;
        }

        public static /* synthetic */ ParksThemeConfigContent copy$default(ParksThemeConfigContent parksThemeConfigContent, MADrawableSpec mADrawableSpec, MAColorType mAColorType, MAColorType mAColorType2, int i, Object obj) {
            if ((i & 1) != 0) {
                mADrawableSpec = parksThemeConfigContent.parkSectionHeaderBackgroundDrawableSpec;
            }
            if ((i & 2) != 0) {
                mAColorType = parksThemeConfigContent.sectionHeaderBackgroundColor;
            }
            if ((i & 4) != 0) {
                mAColorType2 = parksThemeConfigContent.tabTextColor;
            }
            return parksThemeConfigContent.copy(mADrawableSpec, mAColorType, mAColorType2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MADrawableSpec getParkSectionHeaderBackgroundDrawableSpec() {
            return this.parkSectionHeaderBackgroundDrawableSpec;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAColorType getSectionHeaderBackgroundColor() {
            return this.sectionHeaderBackgroundColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAColorType getTabTextColor() {
            return this.tabTextColor;
        }

        @NotNull
        public final ParksThemeConfigContent copy(@NotNull MADrawableSpec parkSectionHeaderBackgroundDrawableSpec, @NotNull MAColorType sectionHeaderBackgroundColor, @NotNull MAColorType tabTextColor) {
            Intrinsics.checkNotNullParameter(parkSectionHeaderBackgroundDrawableSpec, "parkSectionHeaderBackgroundDrawableSpec");
            Intrinsics.checkNotNullParameter(sectionHeaderBackgroundColor, "sectionHeaderBackgroundColor");
            Intrinsics.checkNotNullParameter(tabTextColor, "tabTextColor");
            return new ParksThemeConfigContent(parkSectionHeaderBackgroundDrawableSpec, sectionHeaderBackgroundColor, tabTextColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParksThemeConfigContent)) {
                return false;
            }
            ParksThemeConfigContent parksThemeConfigContent = (ParksThemeConfigContent) other;
            return Intrinsics.areEqual(this.parkSectionHeaderBackgroundDrawableSpec, parksThemeConfigContent.parkSectionHeaderBackgroundDrawableSpec) && Intrinsics.areEqual(this.sectionHeaderBackgroundColor, parksThemeConfigContent.sectionHeaderBackgroundColor) && Intrinsics.areEqual(this.tabTextColor, parksThemeConfigContent.tabTextColor);
        }

        @NotNull
        public final MADrawableSpec getParkSectionHeaderBackgroundDrawableSpec() {
            return this.parkSectionHeaderBackgroundDrawableSpec;
        }

        @NotNull
        public final MAColorType getSectionHeaderBackgroundColor() {
            return this.sectionHeaderBackgroundColor;
        }

        @NotNull
        public final MAColorType getTabTextColor() {
            return this.tabTextColor;
        }

        public int hashCode() {
            return (((this.parkSectionHeaderBackgroundDrawableSpec.hashCode() * 31) + this.sectionHeaderBackgroundColor.hashCode()) * 31) + this.tabTextColor.hashCode();
        }

        @NotNull
        public String toString() {
            return "ParksThemeConfigContent(parkSectionHeaderBackgroundDrawableSpec=" + this.parkSectionHeaderBackgroundDrawableSpec + ", sectionHeaderBackgroundColor=" + this.sectionHeaderBackgroundColor + ", tabTextColor=" + this.tabTextColor + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerBackgroundData;", "", "gradientColorEnd", "", "gradientColorStart", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGradientColorEnd", "()Ljava/lang/String;", "getGradientColorStart", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardBannerBackgroundData {

        @NotNull
        private final String gradientColorEnd;

        @NotNull
        private final String gradientColorStart;

        public TipBoardBannerBackgroundData(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "gradientColorEnd");
            Intrinsics.checkNotNullParameter(str2, "gradientColorStart");
            this.gradientColorEnd = str;
            this.gradientColorStart = str2;
        }

        public static /* synthetic */ TipBoardBannerBackgroundData copy$default(TipBoardBannerBackgroundData tipBoardBannerBackgroundData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tipBoardBannerBackgroundData.gradientColorEnd;
            }
            if ((i & 2) != 0) {
                str2 = tipBoardBannerBackgroundData.gradientColorStart;
            }
            return tipBoardBannerBackgroundData.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGradientColorEnd() {
            return this.gradientColorEnd;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGradientColorStart() {
            return this.gradientColorStart;
        }

        @NotNull
        public final TipBoardBannerBackgroundData copy(@NotNull String gradientColorEnd, @NotNull String gradientColorStart) {
            Intrinsics.checkNotNullParameter(gradientColorEnd, "gradientColorEnd");
            Intrinsics.checkNotNullParameter(gradientColorStart, "gradientColorStart");
            return new TipBoardBannerBackgroundData(gradientColorEnd, gradientColorStart);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardBannerBackgroundData)) {
                return false;
            }
            TipBoardBannerBackgroundData tipBoardBannerBackgroundData = (TipBoardBannerBackgroundData) other;
            return Intrinsics.areEqual(this.gradientColorEnd, tipBoardBannerBackgroundData.gradientColorEnd) && Intrinsics.areEqual(this.gradientColorStart, tipBoardBannerBackgroundData.gradientColorStart);
        }

        @NotNull
        public final String getGradientColorEnd() {
            return this.gradientColorEnd;
        }

        @NotNull
        public final String getGradientColorStart() {
            return this.gradientColorStart;
        }

        public int hashCode() {
            return (this.gradientColorEnd.hashCode() * 31) + this.gradientColorStart.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardBannerBackgroundData(gradientColorEnd=" + this.gradientColorEnd + ", gradientColorStart=" + this.gradientColorStart + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0007J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerStateContent;", "", "geniePlusIconAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "bannerCopy", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bannerCopyColor", "", "drawerCopyMajor", "drawerCopyMinor", "ctaCopy", "v2CtaCopy", "ctaCopyColor", "rightCaretAsset", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getGeniePlusIconAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getBannerCopy", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getBannerCopyColor", "()Ljava/lang/String;", "getDrawerCopyMajor", "getDrawerCopyMinor", "getCtaCopy", "getV2CtaCopy", "getCtaCopyColor", "getRightCaretAsset", "insertParkCopyIntoDrawerMajorText", "parkCopy", "getFormattedV2CtaCopy", "placeholderReplacement", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardBannerStateContent {

        @NotNull
        private static final String PARK_PLACEHOLDER = "{parkNames}";

        @NotNull
        private static final String TEXT_PLACEHOLDER = "{placeholder}";

        @NotNull
        private final TextWithAccessibility bannerCopy;

        @NotNull
        private final String bannerCopyColor;

        @NotNull
        private final TextWithAccessibility ctaCopy;

        @NotNull
        private final String ctaCopyColor;

        @NotNull
        private final TextWithAccessibility drawerCopyMajor;

        @NotNull
        private final TextWithAccessibility drawerCopyMinor;

        @Nullable
        private final MAAssetType geniePlusIconAsset;

        @Nullable
        private final MAAssetType rightCaretAsset;

        @NotNull
        private final TextWithAccessibility v2CtaCopy;

        public TipBoardBannerStateContent(@Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull String str2, @Nullable MAAssetType mAAssetType2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "bannerCopy");
            Intrinsics.checkNotNullParameter(str, "bannerCopyColor");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "drawerCopyMajor");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "drawerCopyMinor");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "ctaCopy");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "v2CtaCopy");
            Intrinsics.checkNotNullParameter(str2, "ctaCopyColor");
            this.geniePlusIconAsset = mAAssetType;
            this.bannerCopy = textWithAccessibility;
            this.bannerCopyColor = str;
            this.drawerCopyMajor = textWithAccessibility2;
            this.drawerCopyMinor = textWithAccessibility3;
            this.ctaCopy = textWithAccessibility4;
            this.v2CtaCopy = textWithAccessibility5;
            this.ctaCopyColor = str2;
            this.rightCaretAsset = mAAssetType2;
        }

        public static /* synthetic */ TipBoardBannerStateContent copy$default(TipBoardBannerStateContent tipBoardBannerStateContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, String str, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, String str2, MAAssetType mAAssetType2, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = tipBoardBannerStateContent.geniePlusIconAsset;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = tipBoardBannerStateContent.bannerCopy;
            }
            if ((i & 4) != 0) {
                str = tipBoardBannerStateContent.bannerCopyColor;
            }
            if ((i & 8) != 0) {
                textWithAccessibility2 = tipBoardBannerStateContent.drawerCopyMajor;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = tipBoardBannerStateContent.drawerCopyMinor;
            }
            if ((i & 32) != 0) {
                textWithAccessibility4 = tipBoardBannerStateContent.ctaCopy;
            }
            if ((i & 64) != 0) {
                textWithAccessibility5 = tipBoardBannerStateContent.v2CtaCopy;
            }
            if ((i & 128) != 0) {
                str2 = tipBoardBannerStateContent.ctaCopyColor;
            }
            if ((i & 256) != 0) {
                mAAssetType2 = tipBoardBannerStateContent.rightCaretAsset;
            }
            String str3 = str2;
            MAAssetType mAAssetType3 = mAAssetType2;
            TextWithAccessibility textWithAccessibility6 = textWithAccessibility4;
            TextWithAccessibility textWithAccessibility7 = textWithAccessibility5;
            TextWithAccessibility textWithAccessibility8 = textWithAccessibility3;
            String str4 = str;
            return tipBoardBannerStateContent.copy(mAAssetType, textWithAccessibility, str4, textWithAccessibility2, textWithAccessibility8, textWithAccessibility6, textWithAccessibility7, str3, mAAssetType3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getGeniePlusIconAsset() {
            return this.geniePlusIconAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getBannerCopy() {
            return this.bannerCopy;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBannerCopyColor() {
            return this.bannerCopyColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getDrawerCopyMajor() {
            return this.drawerCopyMajor;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getDrawerCopyMinor() {
            return this.drawerCopyMinor;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getCtaCopy() {
            return this.ctaCopy;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final TextWithAccessibility getV2CtaCopy() {
            return this.v2CtaCopy;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCtaCopyColor() {
            return this.ctaCopyColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final MAAssetType getRightCaretAsset() {
            return this.rightCaretAsset;
        }

        @NotNull
        public final TipBoardBannerStateContent copy(@Nullable MAAssetType geniePlusIconAsset, @NotNull TextWithAccessibility bannerCopy, @NotNull String bannerCopyColor, @NotNull TextWithAccessibility drawerCopyMajor, @NotNull TextWithAccessibility drawerCopyMinor, @NotNull TextWithAccessibility ctaCopy, @NotNull TextWithAccessibility v2CtaCopy, @NotNull String ctaCopyColor, @Nullable MAAssetType rightCaretAsset) {
            Intrinsics.checkNotNullParameter(bannerCopy, "bannerCopy");
            Intrinsics.checkNotNullParameter(bannerCopyColor, "bannerCopyColor");
            Intrinsics.checkNotNullParameter(drawerCopyMajor, "drawerCopyMajor");
            Intrinsics.checkNotNullParameter(drawerCopyMinor, "drawerCopyMinor");
            Intrinsics.checkNotNullParameter(ctaCopy, "ctaCopy");
            Intrinsics.checkNotNullParameter(v2CtaCopy, "v2CtaCopy");
            Intrinsics.checkNotNullParameter(ctaCopyColor, "ctaCopyColor");
            return new TipBoardBannerStateContent(geniePlusIconAsset, bannerCopy, bannerCopyColor, drawerCopyMajor, drawerCopyMinor, ctaCopy, v2CtaCopy, ctaCopyColor, rightCaretAsset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardBannerStateContent)) {
                return false;
            }
            TipBoardBannerStateContent tipBoardBannerStateContent = (TipBoardBannerStateContent) other;
            return Intrinsics.areEqual(this.geniePlusIconAsset, tipBoardBannerStateContent.geniePlusIconAsset) && Intrinsics.areEqual(this.bannerCopy, tipBoardBannerStateContent.bannerCopy) && Intrinsics.areEqual(this.bannerCopyColor, tipBoardBannerStateContent.bannerCopyColor) && Intrinsics.areEqual(this.drawerCopyMajor, tipBoardBannerStateContent.drawerCopyMajor) && Intrinsics.areEqual(this.drawerCopyMinor, tipBoardBannerStateContent.drawerCopyMinor) && Intrinsics.areEqual(this.ctaCopy, tipBoardBannerStateContent.ctaCopy) && Intrinsics.areEqual(this.v2CtaCopy, tipBoardBannerStateContent.v2CtaCopy) && Intrinsics.areEqual(this.ctaCopyColor, tipBoardBannerStateContent.ctaCopyColor) && Intrinsics.areEqual(this.rightCaretAsset, tipBoardBannerStateContent.rightCaretAsset);
        }

        @NotNull
        public final TextWithAccessibility getBannerCopy() {
            return this.bannerCopy;
        }

        @NotNull
        public final String getBannerCopyColor() {
            return this.bannerCopyColor;
        }

        @NotNull
        public final TextWithAccessibility getCtaCopy() {
            return this.ctaCopy;
        }

        @NotNull
        public final String getCtaCopyColor() {
            return this.ctaCopyColor;
        }

        @NotNull
        public final TextWithAccessibility getDrawerCopyMajor() {
            return this.drawerCopyMajor;
        }

        @NotNull
        public final TextWithAccessibility getDrawerCopyMinor() {
            return this.drawerCopyMinor;
        }

        @NotNull
        public final TextWithAccessibility getFormattedV2CtaCopy(@NotNull String placeholderReplacement) {
            Intrinsics.checkNotNullParameter(placeholderReplacement, "placeholderReplacement");
            return new TextWithAccessibility(StringsKt.replace$default(this.v2CtaCopy.getText(), TEXT_PLACEHOLDER, placeholderReplacement, false, 4, (Object) null), StringsKt.replace$default(this.v2CtaCopy.getAccessibilityText(), TEXT_PLACEHOLDER, placeholderReplacement, false, 4, (Object) null));
        }

        @Nullable
        public final MAAssetType getGeniePlusIconAsset() {
            return this.geniePlusIconAsset;
        }

        @Nullable
        public final MAAssetType getRightCaretAsset() {
            return this.rightCaretAsset;
        }

        @NotNull
        public final TextWithAccessibility getV2CtaCopy() {
            return this.v2CtaCopy;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.geniePlusIconAsset;
            int iHashCode = (((((((((((((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.bannerCopy.hashCode()) * 31) + this.bannerCopyColor.hashCode()) * 31) + this.drawerCopyMajor.hashCode()) * 31) + this.drawerCopyMinor.hashCode()) * 31) + this.ctaCopy.hashCode()) * 31) + this.v2CtaCopy.hashCode()) * 31) + this.ctaCopyColor.hashCode()) * 31;
            MAAssetType mAAssetType2 = this.rightCaretAsset;
            return iHashCode + (mAAssetType2 != null ? mAAssetType2.hashCode() : 0);
        }

        @NotNull
        public final TextWithAccessibility insertParkCopyIntoDrawerMajorText(@NotNull String parkCopy) {
            Intrinsics.checkNotNullParameter(parkCopy, "parkCopy");
            return new TextWithAccessibility(StringsKt.replace$default(this.drawerCopyMajor.getText(), PARK_PLACEHOLDER, parkCopy, false, 4, (Object) null), StringsKt.replace$default(this.drawerCopyMajor.getAccessibilityText(), PARK_PLACEHOLDER, parkCopy, false, 4, (Object) null));
        }

        @NotNull
        public String toString() {
            return "TipBoardBannerStateContent(geniePlusIconAsset=" + this.geniePlusIconAsset + ", bannerCopy=" + this.bannerCopy + ", bannerCopyColor=" + this.bannerCopyColor + ", drawerCopyMajor=" + this.drawerCopyMajor + ", drawerCopyMinor=" + this.drawerCopyMinor + ", ctaCopy=" + this.ctaCopy + ", v2CtaCopy=" + this.v2CtaCopy + ", ctaCopyColor=" + this.ctaCopyColor + ", rightCaretAsset=" + this.rightCaretAsset + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content;", "", "tipBoardGeniePlusPurchasedBannerStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerPurchasedStateV2Content;", "tipBoardGeniePlusNotPurchasedBannerStates", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerContentV2;", "commonMappedKeys", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerPurchasedStateV2Content;Ljava/util/Map;Ljava/util/Map;)V", "getTipBoardGeniePlusPurchasedBannerStates", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerPurchasedStateV2Content;", "getTipBoardGeniePlusNotPurchasedBannerStates", "()Ljava/util/Map;", "getCommonMappedKeys", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "TipBoardBannerPurchasedStateV2Content", "TipBoardBannerContentV2", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardBannerV2Content {

        @NotNull
        private final Map<String, String> commonMappedKeys;

        @NotNull
        private final Map<String, TipBoardBannerContentV2> tipBoardGeniePlusNotPurchasedBannerStates;

        @NotNull
        private final TipBoardBannerPurchasedStateV2Content tipBoardGeniePlusPurchasedBannerStates;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JH\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerContentV2;", "", "assetId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "ctaIconAsset", TextBundle.TEXT_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "isTappable", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Boolean;)V", "getAssetId", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCtaIconAsset", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerContentV2;", "equals", "other", "hashCode", "", "toString", "", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TipBoardBannerContentV2 {

            @NotNull
            private static final String BOOK_LATER_DATE = "{bookLaterDate}";

            @NotNull
            private static final String BOOK_LATER_TIME = "{bookLaterTime}";

            @NotNull
            private static final String NOW = "{now}";

            @NotNull
            private static final String PURCHASE_ANOTHER = "{purchaseAnother}";

            @NotNull
            private static final String PURCHASE_LATER_TIME = "{purchaseLaterTime}";

            @NotNull
            private static final String TIME = "{time}";

            @Nullable
            private final MAAssetType assetId;

            @Nullable
            private final MAAssetType ctaIconAsset;

            @Nullable
            private final TextWithAccessibility description;

            @Nullable
            private final Boolean isTappable;

            @NotNull
            private final TextWithAccessibility text;

            public TipBoardBannerContentV2(@Nullable MAAssetType mAAssetType, @Nullable MAAssetType mAAssetType2, @NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, TextBundle.TEXT_ENTRY);
                this.assetId = mAAssetType;
                this.ctaIconAsset = mAAssetType2;
                this.text = textWithAccessibility;
                this.description = textWithAccessibility2;
                this.isTappable = bool;
            }

            public static /* synthetic */ TipBoardBannerContentV2 copy$default(TipBoardBannerContentV2 tipBoardBannerContentV2, MAAssetType mAAssetType, MAAssetType mAAssetType2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAAssetType = tipBoardBannerContentV2.assetId;
                }
                if ((i & 2) != 0) {
                    mAAssetType2 = tipBoardBannerContentV2.ctaIconAsset;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility = tipBoardBannerContentV2.text;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility2 = tipBoardBannerContentV2.description;
                }
                if ((i & 16) != 0) {
                    bool = tipBoardBannerContentV2.isTappable;
                }
                Boolean bool2 = bool;
                TextWithAccessibility textWithAccessibility3 = textWithAccessibility;
                return tipBoardBannerContentV2.copy(mAAssetType, mAAssetType2, textWithAccessibility3, textWithAccessibility2, bool2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAAssetType getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAAssetType getCtaIconAsset() {
                return this.ctaIconAsset;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getText() {
                return this.text;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Boolean getIsTappable() {
                return this.isTappable;
            }

            @NotNull
            public final TipBoardBannerContentV2 copy(@Nullable MAAssetType assetId, @Nullable MAAssetType ctaIconAsset, @NotNull TextWithAccessibility text, @Nullable TextWithAccessibility description, @Nullable Boolean isTappable) {
                Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
                return new TipBoardBannerContentV2(assetId, ctaIconAsset, text, description, isTappable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TipBoardBannerContentV2)) {
                    return false;
                }
                TipBoardBannerContentV2 tipBoardBannerContentV2 = (TipBoardBannerContentV2) other;
                return Intrinsics.areEqual(this.assetId, tipBoardBannerContentV2.assetId) && Intrinsics.areEqual(this.ctaIconAsset, tipBoardBannerContentV2.ctaIconAsset) && Intrinsics.areEqual(this.text, tipBoardBannerContentV2.text) && Intrinsics.areEqual(this.description, tipBoardBannerContentV2.description) && Intrinsics.areEqual(this.isTappable, tipBoardBannerContentV2.isTappable);
            }

            @Nullable
            public final MAAssetType getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final MAAssetType getCtaIconAsset() {
                return this.ctaIconAsset;
            }

            @Nullable
            public final TextWithAccessibility getDescription() {
                return this.description;
            }

            @NotNull
            public final TextWithAccessibility getText() {
                return this.text;
            }

            public int hashCode() {
                MAAssetType mAAssetType = this.assetId;
                int iHashCode = (mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31;
                MAAssetType mAAssetType2 = this.ctaIconAsset;
                int iHashCode2 = (((iHashCode + (mAAssetType2 == null ? 0 : mAAssetType2.hashCode())) * 31) + this.text.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.description;
                int iHashCode3 = (iHashCode2 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
                Boolean bool = this.isTappable;
                return iHashCode3 + (bool != null ? bool.hashCode() : 0);
            }

            @Nullable
            public final Boolean isTappable() {
                return this.isTappable;
            }

            @NotNull
            public String toString() {
                return "TipBoardBannerContentV2(assetId=" + this.assetId + ", ctaIconAsset=" + this.ctaIconAsset + ", text=" + this.text + ", description=" + this.description + ", isTappable=" + this.isTappable + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003JO\u0010\u0011\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerPurchasedStateV2Content;", "", "bannerBookingSelectionDisplayState", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBannerV2Content$TipBoardBannerContentV2;", "bannerPurchaseCTA", "bannerPurchasedFooter", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getBannerBookingSelectionDisplayState", "()Ljava/util/Map;", "getBannerPurchaseCTA", "getBannerPurchasedFooter", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TipBoardBannerPurchasedStateV2Content {

            @Nullable
            private final Map<String, TipBoardBannerContentV2> bannerBookingSelectionDisplayState;

            @Nullable
            private final Map<String, TipBoardBannerContentV2> bannerPurchaseCTA;

            @NotNull
            private final Map<String, TipBoardBannerContentV2> bannerPurchasedFooter;

            public TipBoardBannerPurchasedStateV2Content(@Nullable Map<String, TipBoardBannerContentV2> map, @Nullable Map<String, TipBoardBannerContentV2> map2, @NotNull Map<String, TipBoardBannerContentV2> map3) {
                Intrinsics.checkNotNullParameter(map3, "bannerPurchasedFooter");
                this.bannerBookingSelectionDisplayState = map;
                this.bannerPurchaseCTA = map2;
                this.bannerPurchasedFooter = map3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ TipBoardBannerPurchasedStateV2Content copy$default(TipBoardBannerPurchasedStateV2Content tipBoardBannerPurchasedStateV2Content, Map map, Map map2, Map map3, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = tipBoardBannerPurchasedStateV2Content.bannerBookingSelectionDisplayState;
                }
                if ((i & 2) != 0) {
                    map2 = tipBoardBannerPurchasedStateV2Content.bannerPurchaseCTA;
                }
                if ((i & 4) != 0) {
                    map3 = tipBoardBannerPurchasedStateV2Content.bannerPurchasedFooter;
                }
                return tipBoardBannerPurchasedStateV2Content.copy(map, map2, map3);
            }

            @Nullable
            public final Map<String, TipBoardBannerContentV2> component1() {
                return this.bannerBookingSelectionDisplayState;
            }

            @Nullable
            public final Map<String, TipBoardBannerContentV2> component2() {
                return this.bannerPurchaseCTA;
            }

            @NotNull
            public final Map<String, TipBoardBannerContentV2> component3() {
                return this.bannerPurchasedFooter;
            }

            @NotNull
            public final TipBoardBannerPurchasedStateV2Content copy(@Nullable Map<String, TipBoardBannerContentV2> bannerBookingSelectionDisplayState, @Nullable Map<String, TipBoardBannerContentV2> bannerPurchaseCTA, @NotNull Map<String, TipBoardBannerContentV2> bannerPurchasedFooter) {
                Intrinsics.checkNotNullParameter(bannerPurchasedFooter, "bannerPurchasedFooter");
                return new TipBoardBannerPurchasedStateV2Content(bannerBookingSelectionDisplayState, bannerPurchaseCTA, bannerPurchasedFooter);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TipBoardBannerPurchasedStateV2Content)) {
                    return false;
                }
                TipBoardBannerPurchasedStateV2Content tipBoardBannerPurchasedStateV2Content = (TipBoardBannerPurchasedStateV2Content) other;
                return Intrinsics.areEqual(this.bannerBookingSelectionDisplayState, tipBoardBannerPurchasedStateV2Content.bannerBookingSelectionDisplayState) && Intrinsics.areEqual(this.bannerPurchaseCTA, tipBoardBannerPurchasedStateV2Content.bannerPurchaseCTA) && Intrinsics.areEqual(this.bannerPurchasedFooter, tipBoardBannerPurchasedStateV2Content.bannerPurchasedFooter);
            }

            @Nullable
            public final Map<String, TipBoardBannerContentV2> getBannerBookingSelectionDisplayState() {
                return this.bannerBookingSelectionDisplayState;
            }

            @Nullable
            public final Map<String, TipBoardBannerContentV2> getBannerPurchaseCTA() {
                return this.bannerPurchaseCTA;
            }

            @NotNull
            public final Map<String, TipBoardBannerContentV2> getBannerPurchasedFooter() {
                return this.bannerPurchasedFooter;
            }

            public int hashCode() {
                Map<String, TipBoardBannerContentV2> map = this.bannerBookingSelectionDisplayState;
                int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
                Map<String, TipBoardBannerContentV2> map2 = this.bannerPurchaseCTA;
                return ((iHashCode + (map2 != null ? map2.hashCode() : 0)) * 31) + this.bannerPurchasedFooter.hashCode();
            }

            @NotNull
            public String toString() {
                return "TipBoardBannerPurchasedStateV2Content(bannerBookingSelectionDisplayState=" + this.bannerBookingSelectionDisplayState + ", bannerPurchaseCTA=" + this.bannerPurchaseCTA + ", bannerPurchasedFooter=" + this.bannerPurchasedFooter + ")";
            }
        }

        public TipBoardBannerV2Content(@NotNull TipBoardBannerPurchasedStateV2Content tipBoardBannerPurchasedStateV2Content, @NotNull Map<String, TipBoardBannerContentV2> map, @NotNull Map<String, String> map2) {
            Intrinsics.checkNotNullParameter(tipBoardBannerPurchasedStateV2Content, "tipBoardGeniePlusPurchasedBannerStates");
            Intrinsics.checkNotNullParameter(map, "tipBoardGeniePlusNotPurchasedBannerStates");
            Intrinsics.checkNotNullParameter(map2, "commonMappedKeys");
            this.tipBoardGeniePlusPurchasedBannerStates = tipBoardBannerPurchasedStateV2Content;
            this.tipBoardGeniePlusNotPurchasedBannerStates = map;
            this.commonMappedKeys = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TipBoardBannerV2Content copy$default(TipBoardBannerV2Content tipBoardBannerV2Content, TipBoardBannerPurchasedStateV2Content tipBoardBannerPurchasedStateV2Content, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardBannerPurchasedStateV2Content = tipBoardBannerV2Content.tipBoardGeniePlusPurchasedBannerStates;
            }
            if ((i & 2) != 0) {
                map = tipBoardBannerV2Content.tipBoardGeniePlusNotPurchasedBannerStates;
            }
            if ((i & 4) != 0) {
                map2 = tipBoardBannerV2Content.commonMappedKeys;
            }
            return tipBoardBannerV2Content.copy(tipBoardBannerPurchasedStateV2Content, map, map2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardBannerPurchasedStateV2Content getTipBoardGeniePlusPurchasedBannerStates() {
            return this.tipBoardGeniePlusPurchasedBannerStates;
        }

        @NotNull
        public final Map<String, TipBoardBannerContentV2> component2() {
            return this.tipBoardGeniePlusNotPurchasedBannerStates;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.commonMappedKeys;
        }

        @NotNull
        public final TipBoardBannerV2Content copy(@NotNull TipBoardBannerPurchasedStateV2Content tipBoardGeniePlusPurchasedBannerStates, @NotNull Map<String, TipBoardBannerContentV2> tipBoardGeniePlusNotPurchasedBannerStates, @NotNull Map<String, String> commonMappedKeys) {
            Intrinsics.checkNotNullParameter(tipBoardGeniePlusPurchasedBannerStates, "tipBoardGeniePlusPurchasedBannerStates");
            Intrinsics.checkNotNullParameter(tipBoardGeniePlusNotPurchasedBannerStates, "tipBoardGeniePlusNotPurchasedBannerStates");
            Intrinsics.checkNotNullParameter(commonMappedKeys, "commonMappedKeys");
            return new TipBoardBannerV2Content(tipBoardGeniePlusPurchasedBannerStates, tipBoardGeniePlusNotPurchasedBannerStates, commonMappedKeys);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardBannerV2Content)) {
                return false;
            }
            TipBoardBannerV2Content tipBoardBannerV2Content = (TipBoardBannerV2Content) other;
            return Intrinsics.areEqual(this.tipBoardGeniePlusPurchasedBannerStates, tipBoardBannerV2Content.tipBoardGeniePlusPurchasedBannerStates) && Intrinsics.areEqual(this.tipBoardGeniePlusNotPurchasedBannerStates, tipBoardBannerV2Content.tipBoardGeniePlusNotPurchasedBannerStates) && Intrinsics.areEqual(this.commonMappedKeys, tipBoardBannerV2Content.commonMappedKeys);
        }

        @NotNull
        public final Map<String, String> getCommonMappedKeys() {
            return this.commonMappedKeys;
        }

        @NotNull
        public final Map<String, TipBoardBannerContentV2> getTipBoardGeniePlusNotPurchasedBannerStates() {
            return this.tipBoardGeniePlusNotPurchasedBannerStates;
        }

        @NotNull
        public final TipBoardBannerPurchasedStateV2Content getTipBoardGeniePlusPurchasedBannerStates() {
            return this.tipBoardGeniePlusPurchasedBannerStates;
        }

        public int hashCode() {
            return (((this.tipBoardGeniePlusPurchasedBannerStates.hashCode() * 31) + this.tipBoardGeniePlusNotPurchasedBannerStates.hashCode()) * 31) + this.commonMappedKeys.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardBannerV2Content(tipBoardGeniePlusPurchasedBannerStates=" + this.tipBoardGeniePlusPurchasedBannerStates + ", tipBoardGeniePlusNotPurchasedBannerStates=" + this.tipBoardGeniePlusNotPurchasedBannerStates + ", commonMappedKeys=" + this.commonMappedKeys + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBrcCommonContent;", "", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardBrcCommonContent {

        @Nullable
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility title;

        public TipBoardBrcCommonContent(@NotNull TextWithAccessibility textWithAccessibility, @Nullable MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
            this.title = textWithAccessibility;
            this.asset = mAAssetType;
        }

        public static /* synthetic */ TipBoardBrcCommonContent copy$default(TipBoardBrcCommonContent tipBoardBrcCommonContent, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = tipBoardBrcCommonContent.title;
            }
            if ((i & 2) != 0) {
                mAAssetType = tipBoardBrcCommonContent.asset;
            }
            return tipBoardBrcCommonContent.copy(textWithAccessibility, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TipBoardBrcCommonContent copy(@NotNull TextWithAccessibility title, @Nullable MAAssetType asset) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            return new TipBoardBrcCommonContent(title, asset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardBrcCommonContent)) {
                return false;
            }
            TipBoardBrcCommonContent tipBoardBrcCommonContent = (TipBoardBrcCommonContent) other;
            return Intrinsics.areEqual(this.title, tipBoardBrcCommonContent.title) && Intrinsics.areEqual(this.asset, tipBoardBrcCommonContent.asset);
        }

        @Nullable
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            MAAssetType mAAssetType = this.asset;
            return iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode());
        }

        @NotNull
        public String toString() {
            return "TipBoardBrcCommonContent(title=" + this.title + ", asset=" + this.asset + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerContent;", "", "llEntranceBanner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$LLEntranceBanner;", "multiPass", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardMultiPassBundleBannerContent;", "premier", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardPremiumBundleBanner;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CommonCtaBundleContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$LLEntranceBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardMultiPassBundleBannerContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardPremiumBundleBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CommonCtaBundleContent;)V", "getLlEntranceBanner", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$LLEntranceBanner;", "getMultiPass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardMultiPassBundleBannerContent;", "getPremier", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardPremiumBundleBanner;", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CommonCtaBundleContent;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardBundleBannerContent {

        @NotNull
        private final CommonCtaBundleContent cta;

        @NotNull
        private final LLEntranceBanner llEntranceBanner;

        @NotNull
        private final TipBoardMultiPassBundleBannerContent multiPass;

        @NotNull
        private final TipBoardPremiumBundleBanner premier;

        public TipBoardBundleBannerContent(@NotNull LLEntranceBanner lLEntranceBanner, @NotNull TipBoardMultiPassBundleBannerContent tipBoardMultiPassBundleBannerContent, @NotNull TipBoardPremiumBundleBanner tipBoardPremiumBundleBanner, @NotNull CommonCtaBundleContent commonCtaBundleContent) {
            Intrinsics.checkNotNullParameter(lLEntranceBanner, "llEntranceBanner");
            Intrinsics.checkNotNullParameter(tipBoardMultiPassBundleBannerContent, "multiPass");
            Intrinsics.checkNotNullParameter(tipBoardPremiumBundleBanner, "premier");
            Intrinsics.checkNotNullParameter(commonCtaBundleContent, "cta");
            this.llEntranceBanner = lLEntranceBanner;
            this.multiPass = tipBoardMultiPassBundleBannerContent;
            this.premier = tipBoardPremiumBundleBanner;
            this.cta = commonCtaBundleContent;
        }

        public static /* synthetic */ TipBoardBundleBannerContent copy$default(TipBoardBundleBannerContent tipBoardBundleBannerContent, LLEntranceBanner lLEntranceBanner, TipBoardMultiPassBundleBannerContent tipBoardMultiPassBundleBannerContent, TipBoardPremiumBundleBanner tipBoardPremiumBundleBanner, CommonCtaBundleContent commonCtaBundleContent, int i, Object obj) {
            if ((i & 1) != 0) {
                lLEntranceBanner = tipBoardBundleBannerContent.llEntranceBanner;
            }
            if ((i & 2) != 0) {
                tipBoardMultiPassBundleBannerContent = tipBoardBundleBannerContent.multiPass;
            }
            if ((i & 4) != 0) {
                tipBoardPremiumBundleBanner = tipBoardBundleBannerContent.premier;
            }
            if ((i & 8) != 0) {
                commonCtaBundleContent = tipBoardBundleBannerContent.cta;
            }
            return tipBoardBundleBannerContent.copy(lLEntranceBanner, tipBoardMultiPassBundleBannerContent, tipBoardPremiumBundleBanner, commonCtaBundleContent);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LLEntranceBanner getLlEntranceBanner() {
            return this.llEntranceBanner;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TipBoardMultiPassBundleBannerContent getMultiPass() {
            return this.multiPass;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TipBoardPremiumBundleBanner getPremier() {
            return this.premier;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CommonCtaBundleContent getCta() {
            return this.cta;
        }

        @NotNull
        public final TipBoardBundleBannerContent copy(@NotNull LLEntranceBanner llEntranceBanner, @NotNull TipBoardMultiPassBundleBannerContent multiPass, @NotNull TipBoardPremiumBundleBanner premier, @NotNull CommonCtaBundleContent cta) {
            Intrinsics.checkNotNullParameter(llEntranceBanner, "llEntranceBanner");
            Intrinsics.checkNotNullParameter(multiPass, "multiPass");
            Intrinsics.checkNotNullParameter(premier, "premier");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new TipBoardBundleBannerContent(llEntranceBanner, multiPass, premier, cta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardBundleBannerContent)) {
                return false;
            }
            TipBoardBundleBannerContent tipBoardBundleBannerContent = (TipBoardBundleBannerContent) other;
            return Intrinsics.areEqual(this.llEntranceBanner, tipBoardBundleBannerContent.llEntranceBanner) && Intrinsics.areEqual(this.multiPass, tipBoardBundleBannerContent.multiPass) && Intrinsics.areEqual(this.premier, tipBoardBundleBannerContent.premier) && Intrinsics.areEqual(this.cta, tipBoardBundleBannerContent.cta);
        }

        @NotNull
        public final CommonCtaBundleContent getCta() {
            return this.cta;
        }

        @NotNull
        public final LLEntranceBanner getLlEntranceBanner() {
            return this.llEntranceBanner;
        }

        @NotNull
        public final TipBoardMultiPassBundleBannerContent getMultiPass() {
            return this.multiPass;
        }

        @NotNull
        public final TipBoardPremiumBundleBanner getPremier() {
            return this.premier;
        }

        public int hashCode() {
            return (((((this.llEntranceBanner.hashCode() * 31) + this.multiPass.hashCode()) * 31) + this.premier.hashCode()) * 31) + this.cta.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardBundleBannerContent(llEntranceBanner=" + this.llEntranceBanner + ", multiPass=" + this.multiPass + ", premier=" + this.premier + ", cta=" + this.cta + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "", "backgroundImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetId", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "deepLink", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getBackgroundImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAssetId", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDeepLink", "()Ljava/lang/String;", "insertFacilityCopyText", "facilityCopy", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardBundleBannerData {

        @NotNull
        private static final String FACILITY_NAME = "{parkTemplate}";

        @Nullable
        private final MAAssetType assetId;

        @Nullable
        private final MAAssetType backgroundImage;

        @Nullable
        private final String deepLink;

        @NotNull
        private final TextWithAccessibility title;

        public TipBoardBundleBannerData(@Nullable MAAssetType mAAssetType, @Nullable MAAssetType mAAssetType2, @NotNull TextWithAccessibility textWithAccessibility, @Nullable String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
            this.backgroundImage = mAAssetType;
            this.assetId = mAAssetType2;
            this.title = textWithAccessibility;
            this.deepLink = str;
        }

        public static /* synthetic */ TipBoardBundleBannerData copy$default(TipBoardBundleBannerData tipBoardBundleBannerData, MAAssetType mAAssetType, MAAssetType mAAssetType2, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = tipBoardBundleBannerData.backgroundImage;
            }
            if ((i & 2) != 0) {
                mAAssetType2 = tipBoardBundleBannerData.assetId;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = tipBoardBundleBannerData.title;
            }
            if ((i & 8) != 0) {
                str = tipBoardBundleBannerData.deepLink;
            }
            return tipBoardBundleBannerData.copy(mAAssetType, mAAssetType2, textWithAccessibility, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final TipBoardBundleBannerData copy(@Nullable MAAssetType backgroundImage, @Nullable MAAssetType assetId, @NotNull TextWithAccessibility title, @Nullable String deepLink) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            return new TipBoardBundleBannerData(backgroundImage, assetId, title, deepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardBundleBannerData)) {
                return false;
            }
            TipBoardBundleBannerData tipBoardBundleBannerData = (TipBoardBundleBannerData) other;
            return Intrinsics.areEqual(this.backgroundImage, tipBoardBundleBannerData.backgroundImage) && Intrinsics.areEqual(this.assetId, tipBoardBundleBannerData.assetId) && Intrinsics.areEqual(this.title, tipBoardBundleBannerData.title) && Intrinsics.areEqual(this.deepLink, tipBoardBundleBannerData.deepLink);
        }

        @Nullable
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final MAAssetType getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.backgroundImage;
            int iHashCode = (mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31;
            MAAssetType mAAssetType2 = this.assetId;
            int iHashCode2 = (((iHashCode + (mAAssetType2 == null ? 0 : mAAssetType2.hashCode())) * 31) + this.title.hashCode()) * 31;
            String str = this.deepLink;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final TextWithAccessibility insertFacilityCopyText(@NotNull String facilityCopy) {
            Intrinsics.checkNotNullParameter(facilityCopy, "facilityCopy");
            return new TextWithAccessibility(StringsKt.replace$default(this.title.getText(), FACILITY_NAME, facilityCopy, false, 4, (Object) null), StringsKt.replace$default(this.title.getAccessibilityText(), FACILITY_NAME, facilityCopy, false, 4, (Object) null));
        }

        @NotNull
        public String toString() {
            return "TipBoardBundleBannerData(backgroundImage=" + this.backgroundImage + ", assetId=" + this.assetId + ", title=" + this.title + ", deepLink=" + this.deepLink + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackContent;", "", "flex", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;", "individual", "virtualQueue", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;)V", "getFlex", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;", "getIndividual", "getVirtualQueue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardHalfStackContent {

        @NotNull
        private final TipBoardHalfStackProductContent flex;

        @NotNull
        private final TipBoardHalfStackProductContent individual;

        @NotNull
        private final TipBoardHalfStackProductContent virtualQueue;

        public TipBoardHalfStackContent(@NotNull TipBoardHalfStackProductContent tipBoardHalfStackProductContent, @NotNull TipBoardHalfStackProductContent tipBoardHalfStackProductContent2, @NotNull TipBoardHalfStackProductContent tipBoardHalfStackProductContent3) {
            Intrinsics.checkNotNullParameter(tipBoardHalfStackProductContent, "flex");
            Intrinsics.checkNotNullParameter(tipBoardHalfStackProductContent2, "individual");
            Intrinsics.checkNotNullParameter(tipBoardHalfStackProductContent3, "virtualQueue");
            this.flex = tipBoardHalfStackProductContent;
            this.individual = tipBoardHalfStackProductContent2;
            this.virtualQueue = tipBoardHalfStackProductContent3;
        }

        public static /* synthetic */ TipBoardHalfStackContent copy$default(TipBoardHalfStackContent tipBoardHalfStackContent, TipBoardHalfStackProductContent tipBoardHalfStackProductContent, TipBoardHalfStackProductContent tipBoardHalfStackProductContent2, TipBoardHalfStackProductContent tipBoardHalfStackProductContent3, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardHalfStackProductContent = tipBoardHalfStackContent.flex;
            }
            if ((i & 2) != 0) {
                tipBoardHalfStackProductContent2 = tipBoardHalfStackContent.individual;
            }
            if ((i & 4) != 0) {
                tipBoardHalfStackProductContent3 = tipBoardHalfStackContent.virtualQueue;
            }
            return tipBoardHalfStackContent.copy(tipBoardHalfStackProductContent, tipBoardHalfStackProductContent2, tipBoardHalfStackProductContent3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardHalfStackProductContent getFlex() {
            return this.flex;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TipBoardHalfStackProductContent getIndividual() {
            return this.individual;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TipBoardHalfStackProductContent getVirtualQueue() {
            return this.virtualQueue;
        }

        @NotNull
        public final TipBoardHalfStackContent copy(@NotNull TipBoardHalfStackProductContent flex, @NotNull TipBoardHalfStackProductContent individual, @NotNull TipBoardHalfStackProductContent virtualQueue) {
            Intrinsics.checkNotNullParameter(flex, "flex");
            Intrinsics.checkNotNullParameter(individual, "individual");
            Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
            return new TipBoardHalfStackContent(flex, individual, virtualQueue);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardHalfStackContent)) {
                return false;
            }
            TipBoardHalfStackContent tipBoardHalfStackContent = (TipBoardHalfStackContent) other;
            return Intrinsics.areEqual(this.flex, tipBoardHalfStackContent.flex) && Intrinsics.areEqual(this.individual, tipBoardHalfStackContent.individual) && Intrinsics.areEqual(this.virtualQueue, tipBoardHalfStackContent.virtualQueue);
        }

        @NotNull
        public final TipBoardHalfStackProductContent getFlex() {
            return this.flex;
        }

        @NotNull
        public final TipBoardHalfStackProductContent getIndividual() {
            return this.individual;
        }

        @NotNull
        public final TipBoardHalfStackProductContent getVirtualQueue() {
            return this.virtualQueue;
        }

        public int hashCode() {
            return (((this.flex.hashCode() * 31) + this.individual.hashCode()) * 31) + this.virtualQueue.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardHalfStackContent(flex=" + this.flex + ", individual=" + this.individual + ", virtualQueue=" + this.virtualQueue + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductCTA;", "", "assetId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", TextBundle.TEXT_ENTRY, "", "textAccessibility", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Ljava/lang/String;", "getTextAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardHalfStackProductCTA {

        @Nullable
        private final MAAssetType assetId;

        @NotNull
        private final String text;

        @NotNull
        private final String textAccessibility;

        public TipBoardHalfStackProductCTA(@Nullable MAAssetType mAAssetType, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
            Intrinsics.checkNotNullParameter(str2, "textAccessibility");
            this.assetId = mAAssetType;
            this.text = str;
            this.textAccessibility = str2;
        }

        public static /* synthetic */ TipBoardHalfStackProductCTA copy$default(TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA, MAAssetType mAAssetType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = tipBoardHalfStackProductCTA.assetId;
            }
            if ((i & 2) != 0) {
                str = tipBoardHalfStackProductCTA.text;
            }
            if ((i & 4) != 0) {
                str2 = tipBoardHalfStackProductCTA.textAccessibility;
            }
            return tipBoardHalfStackProductCTA.copy(mAAssetType, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @NotNull
        public final TipBoardHalfStackProductCTA copy(@Nullable MAAssetType assetId, @NotNull String text, @NotNull String textAccessibility) {
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            Intrinsics.checkNotNullParameter(textAccessibility, "textAccessibility");
            return new TipBoardHalfStackProductCTA(assetId, text, textAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardHalfStackProductCTA)) {
                return false;
            }
            TipBoardHalfStackProductCTA tipBoardHalfStackProductCTA = (TipBoardHalfStackProductCTA) other;
            return Intrinsics.areEqual(this.assetId, tipBoardHalfStackProductCTA.assetId) && Intrinsics.areEqual(this.text, tipBoardHalfStackProductCTA.text) && Intrinsics.areEqual(this.textAccessibility, tipBoardHalfStackProductCTA.textAccessibility);
        }

        @Nullable
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.assetId;
            return ((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.text.hashCode()) * 31) + this.textAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardHalfStackProductCTA(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductContent;", "", "states", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardHalfStackProductCTA;", "<init>", "(Ljava/util/Map;)V", "getStates", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardHalfStackProductContent {

        @NotNull
        private final Map<String, TipBoardHalfStackProductCTA> states;

        public TipBoardHalfStackProductContent(@NotNull Map<String, TipBoardHalfStackProductCTA> map) {
            Intrinsics.checkNotNullParameter(map, "states");
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TipBoardHalfStackProductContent copy$default(TipBoardHalfStackProductContent tipBoardHalfStackProductContent, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = tipBoardHalfStackProductContent.states;
            }
            return tipBoardHalfStackProductContent.copy(map);
        }

        @NotNull
        public final Map<String, TipBoardHalfStackProductCTA> component1() {
            return this.states;
        }

        @NotNull
        public final TipBoardHalfStackProductContent copy(@NotNull Map<String, TipBoardHalfStackProductCTA> states) {
            Intrinsics.checkNotNullParameter(states, "states");
            return new TipBoardHalfStackProductContent(states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TipBoardHalfStackProductContent) && Intrinsics.areEqual(this.states, ((TipBoardHalfStackProductContent) other).states);
        }

        @NotNull
        public final Map<String, TipBoardHalfStackProductCTA> getStates() {
            return this.states;
        }

        public int hashCode() {
            return this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardHalfStackProductContent(states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardMultiPassBundleBannerContent;", "", "banner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BundleBannerContent;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaMultiPassBundleContent;", "halfStack", "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BundleBannerContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaMultiPassBundleContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BundleBannerContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getBanner", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$BundleBannerContent;", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaMultiPassBundleContent;", "getHalfStack", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardMultiPassBundleBannerContent {

        @NotNull
        private final BundleBannerContent banner;

        @NotNull
        private final CtaMultiPassBundleContent cta;

        @NotNull
        private final BundleBannerContent halfStack;

        @NotNull
        private final TextWithAccessibility heading;

        public TipBoardMultiPassBundleBannerContent(@NotNull BundleBannerContent bundleBannerContent, @NotNull CtaMultiPassBundleContent ctaMultiPassBundleContent, @NotNull BundleBannerContent bundleBannerContent2, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(bundleBannerContent, "banner");
            Intrinsics.checkNotNullParameter(ctaMultiPassBundleContent, "cta");
            Intrinsics.checkNotNullParameter(bundleBannerContent2, "halfStack");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
            this.banner = bundleBannerContent;
            this.cta = ctaMultiPassBundleContent;
            this.halfStack = bundleBannerContent2;
            this.heading = textWithAccessibility;
        }

        public static /* synthetic */ TipBoardMultiPassBundleBannerContent copy$default(TipBoardMultiPassBundleBannerContent tipBoardMultiPassBundleBannerContent, BundleBannerContent bundleBannerContent, CtaMultiPassBundleContent ctaMultiPassBundleContent, BundleBannerContent bundleBannerContent2, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                bundleBannerContent = tipBoardMultiPassBundleBannerContent.banner;
            }
            if ((i & 2) != 0) {
                ctaMultiPassBundleContent = tipBoardMultiPassBundleBannerContent.cta;
            }
            if ((i & 4) != 0) {
                bundleBannerContent2 = tipBoardMultiPassBundleBannerContent.halfStack;
            }
            if ((i & 8) != 0) {
                textWithAccessibility = tipBoardMultiPassBundleBannerContent.heading;
            }
            return tipBoardMultiPassBundleBannerContent.copy(bundleBannerContent, ctaMultiPassBundleContent, bundleBannerContent2, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BundleBannerContent getBanner() {
            return this.banner;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CtaMultiPassBundleContent getCta() {
            return this.cta;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final BundleBannerContent getHalfStack() {
            return this.halfStack;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @NotNull
        public final TipBoardMultiPassBundleBannerContent copy(@NotNull BundleBannerContent banner, @NotNull CtaMultiPassBundleContent cta, @NotNull BundleBannerContent halfStack, @NotNull TextWithAccessibility heading) {
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(halfStack, "halfStack");
            Intrinsics.checkNotNullParameter(heading, "heading");
            return new TipBoardMultiPassBundleBannerContent(banner, cta, halfStack, heading);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardMultiPassBundleBannerContent)) {
                return false;
            }
            TipBoardMultiPassBundleBannerContent tipBoardMultiPassBundleBannerContent = (TipBoardMultiPassBundleBannerContent) other;
            return Intrinsics.areEqual(this.banner, tipBoardMultiPassBundleBannerContent.banner) && Intrinsics.areEqual(this.cta, tipBoardMultiPassBundleBannerContent.cta) && Intrinsics.areEqual(this.halfStack, tipBoardMultiPassBundleBannerContent.halfStack) && Intrinsics.areEqual(this.heading, tipBoardMultiPassBundleBannerContent.heading);
        }

        @NotNull
        public final BundleBannerContent getBanner() {
            return this.banner;
        }

        @NotNull
        public final CtaMultiPassBundleContent getCta() {
            return this.cta;
        }

        @NotNull
        public final BundleBannerContent getHalfStack() {
            return this.halfStack;
        }

        @NotNull
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        public int hashCode() {
            return (((((this.banner.hashCode() * 31) + this.cta.hashCode()) * 31) + this.halfStack.hashCode()) * 31) + this.heading.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardMultiPassBundleBannerContent(banner=" + this.banner + ", cta=" + this.cta + ", halfStack=" + this.halfStack + ", heading=" + this.heading + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OrionTipBoardScreenContent(@NotNull Map<String, TextWithAccessibility> map, @NotNull Map<String, TextWithAccessibility> map2, @NotNull EntitlementOfferGroupsContent entitlementOfferGroupsContent, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str, @NotNull OrionExperienceLoaderContent orionExperienceLoaderContent, @NotNull OrionOnboardingSuggestionBoxContent orionOnboardingSuggestionBoxContent, @NotNull OrionStandByOfferContent orionStandByOfferContent, @NotNull OrionNextShowOfferContent orionNextShowOfferContent, @NotNull OrionVirtualQueueOfferContent orionVirtualQueueOfferContent, @NotNull OrionEaOfferContent orionEaOfferContent, @NotNull OrionFlexOfferContent orionFlexOfferContent, @NotNull OrionMobileOrderOfferContent orionMobileOrderOfferContent, @NotNull OrionWalkUpOfferContent orionWalkUpOfferContent, @NotNull OrionDineReservationOfferContent orionDineReservationOfferContent, @NotNull Map<String, OrionTextWithIcon> map3, @NotNull Map<String, OrionTextWithIcon> map4, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull OrionExperienceLoadingErrorContent orionExperienceLoadingErrorContent, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull Map<String, ParksThemeConfigContent> map5, @NotNull OrionBannerContent orionBannerContent, @NotNull OrionBannerContent orionBannerContent2, @NotNull OrionBannerContent orionBannerContent3, @NotNull OrionBannerContent orionBannerContent4, @NotNull OrionBannerContent orionBannerContent5, @NotNull Map<String, ? extends Map<String, TipBoardBannerStateContent>> map6, boolean z, boolean z2, boolean z3, @NotNull Map<String, String> map7, @NotNull TipBoardHalfStackContent tipBoardHalfStackContent, @NotNull TipBoardBannerV2Content tipBoardBannerV2Content, @NotNull OrionLightningLaneToggleContent orionLightningLaneToggleContent, @NotNull TipBoardBundleBannerContent tipBoardBundleBannerContent, @Nullable TipBoardBannerBackgroundData tipBoardBannerBackgroundData, boolean z4, @NotNull Map<String, TipBoardBrcCommonContent> map8, @NotNull TextWithAccessibility textWithAccessibility9) {
        Intrinsics.checkNotNullParameter(map, "ptrStates");
        Intrinsics.checkNotNullParameter(map2, "locationStates");
        Intrinsics.checkNotNullParameter(entitlementOfferGroupsContent, "entitlementOfferGroupsContent");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "changeLocationCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "editSelections");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "noPreferredExperiences");
        Intrinsics.checkNotNullParameter(str, "itemAccessibility");
        Intrinsics.checkNotNullParameter(orionExperienceLoaderContent, "experienceLoader");
        Intrinsics.checkNotNullParameter(orionOnboardingSuggestionBoxContent, "onboardingSuggestionBox");
        Intrinsics.checkNotNullParameter(orionStandByOfferContent, "standByOffer");
        Intrinsics.checkNotNullParameter(orionNextShowOfferContent, "nextShowOffer");
        Intrinsics.checkNotNullParameter(orionVirtualQueueOfferContent, "virtualQueueOffer");
        Intrinsics.checkNotNullParameter(orionEaOfferContent, "eaOffer");
        Intrinsics.checkNotNullParameter(orionFlexOfferContent, "flexOffer");
        Intrinsics.checkNotNullParameter(orionMobileOrderOfferContent, "mobileOrderOffer");
        Intrinsics.checkNotNullParameter(orionWalkUpOfferContent, "walkUpOffer");
        Intrinsics.checkNotNullParameter(orionDineReservationOfferContent, "dineReservationOffer");
        Intrinsics.checkNotNullParameter(map3, "closedExperienceStates");
        Intrinsics.checkNotNullParameter(map4, "entitlements");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "moreExperiencesSection");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "unavailableExperiencesSection");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "noExperiencesAvailableInfo");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(orionExperienceLoadingErrorContent, "experienceLoadError");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "backToTopCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "changeLocationModalTitle");
        Intrinsics.checkNotNullParameter(map5, "parksThemeConfig");
        Intrinsics.checkNotNullParameter(orionBannerContent, "bannerContent");
        Intrinsics.checkNotNullParameter(orionBannerContent2, "bannerContentUnavailable");
        Intrinsics.checkNotNullParameter(orionBannerContent3, "bannerContentNotPurchased");
        Intrinsics.checkNotNullParameter(orionBannerContent4, "bannerContentNotPurchasedWithPrice");
        Intrinsics.checkNotNullParameter(orionBannerContent5, "bannerContentUnavailableNotPurchased");
        Intrinsics.checkNotNullParameter(map6, "tipBoardGeniePlusBannerStates");
        Intrinsics.checkNotNullParameter(map7, "lightningLaneNavigation");
        Intrinsics.checkNotNullParameter(tipBoardHalfStackContent, "tipBoardHalfStackContent");
        Intrinsics.checkNotNullParameter(tipBoardBannerV2Content, "tipBoardBannerV2Content");
        Intrinsics.checkNotNullParameter(orionLightningLaneToggleContent, "lightningLaneToggle");
        Intrinsics.checkNotNullParameter(tipBoardBundleBannerContent, "tipBoardBundleBannerContent");
        Intrinsics.checkNotNullParameter(map8, "tipBoardBrcContent");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "screenTitle");
        this.ptrStates = map;
        this.locationStates = map2;
        this.entitlementOfferGroupsContent = entitlementOfferGroupsContent;
        this.changeLocationCta = textWithAccessibility;
        this.editSelections = textWithAccessibility2;
        this.noPreferredExperiences = textWithAccessibility3;
        this.itemAccessibility = str;
        this.experienceLoader = orionExperienceLoaderContent;
        this.onboardingSuggestionBox = orionOnboardingSuggestionBoxContent;
        this.standByOffer = orionStandByOfferContent;
        this.nextShowOffer = orionNextShowOfferContent;
        this.virtualQueueOffer = orionVirtualQueueOfferContent;
        this.eaOffer = orionEaOfferContent;
        this.flexOffer = orionFlexOfferContent;
        this.mobileOrderOffer = orionMobileOrderOfferContent;
        this.walkUpOffer = orionWalkUpOfferContent;
        this.dineReservationOffer = orionDineReservationOfferContent;
        this.closedExperienceStates = map3;
        this.entitlements = map4;
        this.moreExperiencesSection = textWithAccessibility4;
        this.unavailableExperiencesSection = textWithAccessibility5;
        this.noExperiencesAvailableInfo = textWithAccessibility6;
        this.legalDisclaimer = textWithAccessibility7;
        this.experienceLoadError = orionExperienceLoadingErrorContent;
        this.backToTopCta = orionTextWithIcon;
        this.changeLocationModalTitle = textWithAccessibility8;
        this.parksThemeConfig = map5;
        this.bannerContent = orionBannerContent;
        this.bannerContentUnavailable = orionBannerContent2;
        this.bannerContentNotPurchased = orionBannerContent3;
        this.bannerContentNotPurchasedWithPrice = orionBannerContent4;
        this.bannerContentUnavailableNotPurchased = orionBannerContent5;
        this.tipBoardGeniePlusBannerStates = map6;
        this.isGeniePlusStaticBannerEnabled = z;
        this.isEnablePreArrivalPlanning = z2;
        this.isEnablePremier = z3;
        this.lightningLaneNavigation = map7;
        this.tipBoardHalfStackContent = tipBoardHalfStackContent;
        this.tipBoardBannerV2Content = tipBoardBannerV2Content;
        this.lightningLaneToggle = orionLightningLaneToggleContent;
        this.tipBoardBundleBannerContent = tipBoardBundleBannerContent;
        this.tipBoardBannerBackgroundColor = tipBoardBannerBackgroundData;
        this.isBRCBrandingDisplayed = z4;
        this.tipBoardBrcContent = map8;
        this.screenTitle = textWithAccessibility9;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> component1() {
        return this.ptrStates;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final OrionStandByOfferContent getStandByOffer() {
        return this.standByOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrionNextShowOfferContent getNextShowOffer() {
        return this.nextShowOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionVirtualQueueOfferContent getVirtualQueueOffer() {
        return this.virtualQueueOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrionEaOfferContent getEaOffer() {
        return this.eaOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final OrionFlexOfferContent getFlexOffer() {
        return this.flexOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final OrionMobileOrderOfferContent getMobileOrderOffer() {
        return this.mobileOrderOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final OrionWalkUpOfferContent getWalkUpOffer() {
        return this.walkUpOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final OrionDineReservationOfferContent getDineReservationOffer() {
        return this.dineReservationOffer;
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> component18() {
        return this.closedExperienceStates;
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> component19() {
        return this.entitlements;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> component2() {
        return this.locationStates;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TextWithAccessibility getMoreExperiencesSection() {
        return this.moreExperiencesSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final TextWithAccessibility getUnavailableExperiencesSection() {
        return this.unavailableExperiencesSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final TextWithAccessibility getNoExperiencesAvailableInfo() {
        return this.noExperiencesAvailableInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final OrionExperienceLoadingErrorContent getExperienceLoadError() {
        return this.experienceLoadError;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final OrionTextWithIcon getBackToTopCta() {
        return this.backToTopCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final TextWithAccessibility getChangeLocationModalTitle() {
        return this.changeLocationModalTitle;
    }

    @NotNull
    public final Map<String, ParksThemeConfigContent> component27() {
        return this.parksThemeConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final OrionBannerContent getBannerContent() {
        return this.bannerContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final OrionBannerContent getBannerContentUnavailable() {
        return this.bannerContentUnavailable;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EntitlementOfferGroupsContent getEntitlementOfferGroupsContent() {
        return this.entitlementOfferGroupsContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final OrionBannerContent getBannerContentNotPurchased() {
        return this.bannerContentNotPurchased;
    }

    @NotNull
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final OrionBannerContent getBannerContentNotPurchasedWithPrice() {
        return this.bannerContentNotPurchasedWithPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final OrionBannerContent getBannerContentUnavailableNotPurchased() {
        return this.bannerContentUnavailableNotPurchased;
    }

    @NotNull
    public final Map<String, Map<String, TipBoardBannerStateContent>> component33() {
        return this.tipBoardGeniePlusBannerStates;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final boolean getIsGeniePlusStaticBannerEnabled() {
        return this.isGeniePlusStaticBannerEnabled;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final boolean getIsEnablePreArrivalPlanning() {
        return this.isEnablePreArrivalPlanning;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final boolean getIsEnablePremier() {
        return this.isEnablePremier;
    }

    @NotNull
    public final Map<String, String> component37() {
        return this.lightningLaneNavigation;
    }

    @NotNull
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final TipBoardHalfStackContent getTipBoardHalfStackContent() {
        return this.tipBoardHalfStackContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final TipBoardBannerV2Content getTipBoardBannerV2Content() {
        return this.tipBoardBannerV2Content;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getChangeLocationCta() {
        return this.changeLocationCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final OrionLightningLaneToggleContent getLightningLaneToggle() {
        return this.lightningLaneToggle;
    }

    @NotNull
    /* JADX INFO: renamed from: component41, reason: from getter */
    public final TipBoardBundleBannerContent getTipBoardBundleBannerContent() {
        return this.tipBoardBundleBannerContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final TipBoardBannerBackgroundData getTipBoardBannerBackgroundColor() {
        return this.tipBoardBannerBackgroundColor;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final boolean getIsBRCBrandingDisplayed() {
        return this.isBRCBrandingDisplayed;
    }

    @NotNull
    public final Map<String, TipBoardBrcCommonContent> component44() {
        return this.tipBoardBrcContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getEditSelections() {
        return this.editSelections;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getNoPreferredExperiences() {
        return this.noPreferredExperiences;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getItemAccessibility() {
        return this.itemAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionExperienceLoaderContent getExperienceLoader() {
        return this.experienceLoader;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionOnboardingSuggestionBoxContent getOnboardingSuggestionBox() {
        return this.onboardingSuggestionBox;
    }

    @NotNull
    public final OrionTipBoardScreenContent copy(@NotNull Map<String, TextWithAccessibility> ptrStates, @NotNull Map<String, TextWithAccessibility> locationStates, @NotNull EntitlementOfferGroupsContent entitlementOfferGroupsContent, @NotNull TextWithAccessibility changeLocationCta, @NotNull TextWithAccessibility editSelections, @NotNull TextWithAccessibility noPreferredExperiences, @NotNull String itemAccessibility, @NotNull OrionExperienceLoaderContent experienceLoader, @NotNull OrionOnboardingSuggestionBoxContent onboardingSuggestionBox, @NotNull OrionStandByOfferContent standByOffer, @NotNull OrionNextShowOfferContent nextShowOffer, @NotNull OrionVirtualQueueOfferContent virtualQueueOffer, @NotNull OrionEaOfferContent eaOffer, @NotNull OrionFlexOfferContent flexOffer, @NotNull OrionMobileOrderOfferContent mobileOrderOffer, @NotNull OrionWalkUpOfferContent walkUpOffer, @NotNull OrionDineReservationOfferContent dineReservationOffer, @NotNull Map<String, OrionTextWithIcon> closedExperienceStates, @NotNull Map<String, OrionTextWithIcon> entitlements, @NotNull TextWithAccessibility moreExperiencesSection, @NotNull TextWithAccessibility unavailableExperiencesSection, @NotNull TextWithAccessibility noExperiencesAvailableInfo, @NotNull TextWithAccessibility legalDisclaimer, @NotNull OrionExperienceLoadingErrorContent experienceLoadError, @NotNull OrionTextWithIcon backToTopCta, @NotNull TextWithAccessibility changeLocationModalTitle, @NotNull Map<String, ParksThemeConfigContent> parksThemeConfig, @NotNull OrionBannerContent bannerContent, @NotNull OrionBannerContent bannerContentUnavailable, @NotNull OrionBannerContent bannerContentNotPurchased, @NotNull OrionBannerContent bannerContentNotPurchasedWithPrice, @NotNull OrionBannerContent bannerContentUnavailableNotPurchased, @NotNull Map<String, ? extends Map<String, TipBoardBannerStateContent>> tipBoardGeniePlusBannerStates, boolean isGeniePlusStaticBannerEnabled, boolean isEnablePreArrivalPlanning, boolean isEnablePremier, @NotNull Map<String, String> lightningLaneNavigation, @NotNull TipBoardHalfStackContent tipBoardHalfStackContent, @NotNull TipBoardBannerV2Content tipBoardBannerV2Content, @NotNull OrionLightningLaneToggleContent lightningLaneToggle, @NotNull TipBoardBundleBannerContent tipBoardBundleBannerContent, @Nullable TipBoardBannerBackgroundData tipBoardBannerBackgroundColor, boolean isBRCBrandingDisplayed, @NotNull Map<String, TipBoardBrcCommonContent> tipBoardBrcContent, @NotNull TextWithAccessibility screenTitle) {
        Intrinsics.checkNotNullParameter(ptrStates, "ptrStates");
        Intrinsics.checkNotNullParameter(locationStates, "locationStates");
        Intrinsics.checkNotNullParameter(entitlementOfferGroupsContent, "entitlementOfferGroupsContent");
        Intrinsics.checkNotNullParameter(changeLocationCta, "changeLocationCta");
        Intrinsics.checkNotNullParameter(editSelections, "editSelections");
        Intrinsics.checkNotNullParameter(noPreferredExperiences, "noPreferredExperiences");
        Intrinsics.checkNotNullParameter(itemAccessibility, "itemAccessibility");
        Intrinsics.checkNotNullParameter(experienceLoader, "experienceLoader");
        Intrinsics.checkNotNullParameter(onboardingSuggestionBox, "onboardingSuggestionBox");
        Intrinsics.checkNotNullParameter(standByOffer, "standByOffer");
        Intrinsics.checkNotNullParameter(nextShowOffer, "nextShowOffer");
        Intrinsics.checkNotNullParameter(virtualQueueOffer, "virtualQueueOffer");
        Intrinsics.checkNotNullParameter(eaOffer, "eaOffer");
        Intrinsics.checkNotNullParameter(flexOffer, "flexOffer");
        Intrinsics.checkNotNullParameter(mobileOrderOffer, "mobileOrderOffer");
        Intrinsics.checkNotNullParameter(walkUpOffer, "walkUpOffer");
        Intrinsics.checkNotNullParameter(dineReservationOffer, "dineReservationOffer");
        Intrinsics.checkNotNullParameter(closedExperienceStates, "closedExperienceStates");
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        Intrinsics.checkNotNullParameter(moreExperiencesSection, "moreExperiencesSection");
        Intrinsics.checkNotNullParameter(unavailableExperiencesSection, "unavailableExperiencesSection");
        Intrinsics.checkNotNullParameter(noExperiencesAvailableInfo, "noExperiencesAvailableInfo");
        Intrinsics.checkNotNullParameter(legalDisclaimer, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(experienceLoadError, "experienceLoadError");
        Intrinsics.checkNotNullParameter(backToTopCta, "backToTopCta");
        Intrinsics.checkNotNullParameter(changeLocationModalTitle, "changeLocationModalTitle");
        Intrinsics.checkNotNullParameter(parksThemeConfig, "parksThemeConfig");
        Intrinsics.checkNotNullParameter(bannerContent, "bannerContent");
        Intrinsics.checkNotNullParameter(bannerContentUnavailable, "bannerContentUnavailable");
        Intrinsics.checkNotNullParameter(bannerContentNotPurchased, "bannerContentNotPurchased");
        Intrinsics.checkNotNullParameter(bannerContentNotPurchasedWithPrice, "bannerContentNotPurchasedWithPrice");
        Intrinsics.checkNotNullParameter(bannerContentUnavailableNotPurchased, "bannerContentUnavailableNotPurchased");
        Intrinsics.checkNotNullParameter(tipBoardGeniePlusBannerStates, "tipBoardGeniePlusBannerStates");
        Intrinsics.checkNotNullParameter(lightningLaneNavigation, "lightningLaneNavigation");
        Intrinsics.checkNotNullParameter(tipBoardHalfStackContent, "tipBoardHalfStackContent");
        Intrinsics.checkNotNullParameter(tipBoardBannerV2Content, "tipBoardBannerV2Content");
        Intrinsics.checkNotNullParameter(lightningLaneToggle, "lightningLaneToggle");
        Intrinsics.checkNotNullParameter(tipBoardBundleBannerContent, "tipBoardBundleBannerContent");
        Intrinsics.checkNotNullParameter(tipBoardBrcContent, "tipBoardBrcContent");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        return new OrionTipBoardScreenContent(ptrStates, locationStates, entitlementOfferGroupsContent, changeLocationCta, editSelections, noPreferredExperiences, itemAccessibility, experienceLoader, onboardingSuggestionBox, standByOffer, nextShowOffer, virtualQueueOffer, eaOffer, flexOffer, mobileOrderOffer, walkUpOffer, dineReservationOffer, closedExperienceStates, entitlements, moreExperiencesSection, unavailableExperiencesSection, noExperiencesAvailableInfo, legalDisclaimer, experienceLoadError, backToTopCta, changeLocationModalTitle, parksThemeConfig, bannerContent, bannerContentUnavailable, bannerContentNotPurchased, bannerContentNotPurchasedWithPrice, bannerContentUnavailableNotPurchased, tipBoardGeniePlusBannerStates, isGeniePlusStaticBannerEnabled, isEnablePreArrivalPlanning, isEnablePremier, lightningLaneNavigation, tipBoardHalfStackContent, tipBoardBannerV2Content, lightningLaneToggle, tipBoardBundleBannerContent, tipBoardBannerBackgroundColor, isBRCBrandingDisplayed, tipBoardBrcContent, screenTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionTipBoardScreenContent)) {
            return false;
        }
        OrionTipBoardScreenContent orionTipBoardScreenContent = (OrionTipBoardScreenContent) other;
        return Intrinsics.areEqual(this.ptrStates, orionTipBoardScreenContent.ptrStates) && Intrinsics.areEqual(this.locationStates, orionTipBoardScreenContent.locationStates) && Intrinsics.areEqual(this.entitlementOfferGroupsContent, orionTipBoardScreenContent.entitlementOfferGroupsContent) && Intrinsics.areEqual(this.changeLocationCta, orionTipBoardScreenContent.changeLocationCta) && Intrinsics.areEqual(this.editSelections, orionTipBoardScreenContent.editSelections) && Intrinsics.areEqual(this.noPreferredExperiences, orionTipBoardScreenContent.noPreferredExperiences) && Intrinsics.areEqual(this.itemAccessibility, orionTipBoardScreenContent.itemAccessibility) && Intrinsics.areEqual(this.experienceLoader, orionTipBoardScreenContent.experienceLoader) && Intrinsics.areEqual(this.onboardingSuggestionBox, orionTipBoardScreenContent.onboardingSuggestionBox) && Intrinsics.areEqual(this.standByOffer, orionTipBoardScreenContent.standByOffer) && Intrinsics.areEqual(this.nextShowOffer, orionTipBoardScreenContent.nextShowOffer) && Intrinsics.areEqual(this.virtualQueueOffer, orionTipBoardScreenContent.virtualQueueOffer) && Intrinsics.areEqual(this.eaOffer, orionTipBoardScreenContent.eaOffer) && Intrinsics.areEqual(this.flexOffer, orionTipBoardScreenContent.flexOffer) && Intrinsics.areEqual(this.mobileOrderOffer, orionTipBoardScreenContent.mobileOrderOffer) && Intrinsics.areEqual(this.walkUpOffer, orionTipBoardScreenContent.walkUpOffer) && Intrinsics.areEqual(this.dineReservationOffer, orionTipBoardScreenContent.dineReservationOffer) && Intrinsics.areEqual(this.closedExperienceStates, orionTipBoardScreenContent.closedExperienceStates) && Intrinsics.areEqual(this.entitlements, orionTipBoardScreenContent.entitlements) && Intrinsics.areEqual(this.moreExperiencesSection, orionTipBoardScreenContent.moreExperiencesSection) && Intrinsics.areEqual(this.unavailableExperiencesSection, orionTipBoardScreenContent.unavailableExperiencesSection) && Intrinsics.areEqual(this.noExperiencesAvailableInfo, orionTipBoardScreenContent.noExperiencesAvailableInfo) && Intrinsics.areEqual(this.legalDisclaimer, orionTipBoardScreenContent.legalDisclaimer) && Intrinsics.areEqual(this.experienceLoadError, orionTipBoardScreenContent.experienceLoadError) && Intrinsics.areEqual(this.backToTopCta, orionTipBoardScreenContent.backToTopCta) && Intrinsics.areEqual(this.changeLocationModalTitle, orionTipBoardScreenContent.changeLocationModalTitle) && Intrinsics.areEqual(this.parksThemeConfig, orionTipBoardScreenContent.parksThemeConfig) && Intrinsics.areEqual(this.bannerContent, orionTipBoardScreenContent.bannerContent) && Intrinsics.areEqual(this.bannerContentUnavailable, orionTipBoardScreenContent.bannerContentUnavailable) && Intrinsics.areEqual(this.bannerContentNotPurchased, orionTipBoardScreenContent.bannerContentNotPurchased) && Intrinsics.areEqual(this.bannerContentNotPurchasedWithPrice, orionTipBoardScreenContent.bannerContentNotPurchasedWithPrice) && Intrinsics.areEqual(this.bannerContentUnavailableNotPurchased, orionTipBoardScreenContent.bannerContentUnavailableNotPurchased) && Intrinsics.areEqual(this.tipBoardGeniePlusBannerStates, orionTipBoardScreenContent.tipBoardGeniePlusBannerStates) && this.isGeniePlusStaticBannerEnabled == orionTipBoardScreenContent.isGeniePlusStaticBannerEnabled && this.isEnablePreArrivalPlanning == orionTipBoardScreenContent.isEnablePreArrivalPlanning && this.isEnablePremier == orionTipBoardScreenContent.isEnablePremier && Intrinsics.areEqual(this.lightningLaneNavigation, orionTipBoardScreenContent.lightningLaneNavigation) && Intrinsics.areEqual(this.tipBoardHalfStackContent, orionTipBoardScreenContent.tipBoardHalfStackContent) && Intrinsics.areEqual(this.tipBoardBannerV2Content, orionTipBoardScreenContent.tipBoardBannerV2Content) && Intrinsics.areEqual(this.lightningLaneToggle, orionTipBoardScreenContent.lightningLaneToggle) && Intrinsics.areEqual(this.tipBoardBundleBannerContent, orionTipBoardScreenContent.tipBoardBundleBannerContent) && Intrinsics.areEqual(this.tipBoardBannerBackgroundColor, orionTipBoardScreenContent.tipBoardBannerBackgroundColor) && this.isBRCBrandingDisplayed == orionTipBoardScreenContent.isBRCBrandingDisplayed && Intrinsics.areEqual(this.tipBoardBrcContent, orionTipBoardScreenContent.tipBoardBrcContent) && Intrinsics.areEqual(this.screenTitle, orionTipBoardScreenContent.screenTitle);
    }

    @NotNull
    public final OrionTextWithIcon getBackToTopCta() {
        return this.backToTopCta;
    }

    @NotNull
    public final OrionBannerContent getBannerContent() {
        return this.bannerContent;
    }

    @NotNull
    public final OrionBannerContent getBannerContentNotPurchased() {
        return this.bannerContentNotPurchased;
    }

    @NotNull
    public final OrionBannerContent getBannerContentNotPurchasedWithPrice() {
        return this.bannerContentNotPurchasedWithPrice;
    }

    @NotNull
    public final OrionBannerContent getBannerContentUnavailable() {
        return this.bannerContentUnavailable;
    }

    @NotNull
    public final OrionBannerContent getBannerContentUnavailableNotPurchased() {
        return this.bannerContentUnavailableNotPurchased;
    }

    @NotNull
    public final TextWithAccessibility getChangeLocationCta() {
        return this.changeLocationCta;
    }

    @NotNull
    public final TextWithAccessibility getChangeLocationModalTitle() {
        return this.changeLocationModalTitle;
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> getClosedExperienceStates() {
        return this.closedExperienceStates;
    }

    @NotNull
    public final OrionDineReservationOfferContent getDineReservationOffer() {
        return this.dineReservationOffer;
    }

    @NotNull
    public final OrionEaOfferContent getEaOffer() {
        return this.eaOffer;
    }

    @NotNull
    public final TextWithAccessibility getEditSelections() {
        return this.editSelections;
    }

    @NotNull
    public final EntitlementOfferGroupsContent getEntitlementOfferGroupsContent() {
        return this.entitlementOfferGroupsContent;
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> getEntitlements() {
        return this.entitlements;
    }

    @NotNull
    public final OrionExperienceLoadingErrorContent getExperienceLoadError() {
        return this.experienceLoadError;
    }

    @NotNull
    public final OrionExperienceLoaderContent getExperienceLoader() {
        return this.experienceLoader;
    }

    @NotNull
    public final OrionFlexOfferContent getFlexOffer() {
        return this.flexOffer;
    }

    @NotNull
    public final String getItemAccessibility() {
        return this.itemAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    public final Map<String, String> getLightningLaneNavigation() {
        return this.lightningLaneNavigation;
    }

    @NotNull
    public final OrionLightningLaneToggleContent getLightningLaneToggle() {
        return this.lightningLaneToggle;
    }

    @Nullable
    public final TextWithAccessibility getLocationState(@NotNull LocationStates locationState) {
        Intrinsics.checkNotNullParameter(locationState, "locationState");
        return this.locationStates.get(locationState.getKey());
    }

    @NotNull
    public final Map<String, TextWithAccessibility> getLocationStates() {
        return this.locationStates;
    }

    @NotNull
    public final OrionMobileOrderOfferContent getMobileOrderOffer() {
        return this.mobileOrderOffer;
    }

    @NotNull
    public final TextWithAccessibility getMoreExperiencesSection() {
        return this.moreExperiencesSection;
    }

    @NotNull
    public final OrionNextShowOfferContent getNextShowOffer() {
        return this.nextShowOffer;
    }

    @NotNull
    public final TextWithAccessibility getNoExperiencesAvailableInfo() {
        return this.noExperiencesAvailableInfo;
    }

    @NotNull
    public final TextWithAccessibility getNoPreferredExperiences() {
        return this.noPreferredExperiences;
    }

    @NotNull
    public final OrionOnboardingSuggestionBoxContent getOnboardingSuggestionBox() {
        return this.onboardingSuggestionBox;
    }

    @NotNull
    public final Map<String, ParksThemeConfigContent> getParksThemeConfig() {
        return this.parksThemeConfig;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> getPtrStates() {
        return this.ptrStates;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final OrionStandByOfferContent getStandByOffer() {
        return this.standByOffer;
    }

    @Nullable
    public final TipBoardBannerBackgroundData getTipBoardBannerBackgroundColor() {
        return this.tipBoardBannerBackgroundColor;
    }

    @NotNull
    public final TipBoardBannerV2Content getTipBoardBannerV2Content() {
        return this.tipBoardBannerV2Content;
    }

    @NotNull
    public final Map<String, TipBoardBrcCommonContent> getTipBoardBrcContent() {
        return this.tipBoardBrcContent;
    }

    @NotNull
    public final TipBoardBundleBannerContent getTipBoardBundleBannerContent() {
        return this.tipBoardBundleBannerContent;
    }

    @NotNull
    public final Map<String, Map<String, TipBoardBannerStateContent>> getTipBoardGeniePlusBannerStates() {
        return this.tipBoardGeniePlusBannerStates;
    }

    @NotNull
    public final TipBoardHalfStackContent getTipBoardHalfStackContent() {
        return this.tipBoardHalfStackContent;
    }

    @NotNull
    public final TextWithAccessibility getUnavailableExperiencesSection() {
        return this.unavailableExperiencesSection;
    }

    @NotNull
    public final OrionVirtualQueueOfferContent getVirtualQueueOffer() {
        return this.virtualQueueOffer;
    }

    @NotNull
    public final OrionWalkUpOfferContent getWalkUpOffer() {
        return this.walkUpOffer;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.ptrStates.hashCode() * 31) + this.locationStates.hashCode()) * 31) + this.entitlementOfferGroupsContent.hashCode()) * 31) + this.changeLocationCta.hashCode()) * 31) + this.editSelections.hashCode()) * 31) + this.noPreferredExperiences.hashCode()) * 31) + this.itemAccessibility.hashCode()) * 31) + this.experienceLoader.hashCode()) * 31) + this.onboardingSuggestionBox.hashCode()) * 31) + this.standByOffer.hashCode()) * 31) + this.nextShowOffer.hashCode()) * 31) + this.virtualQueueOffer.hashCode()) * 31) + this.eaOffer.hashCode()) * 31) + this.flexOffer.hashCode()) * 31) + this.mobileOrderOffer.hashCode()) * 31) + this.walkUpOffer.hashCode()) * 31) + this.dineReservationOffer.hashCode()) * 31) + this.closedExperienceStates.hashCode()) * 31) + this.entitlements.hashCode()) * 31) + this.moreExperiencesSection.hashCode()) * 31) + this.unavailableExperiencesSection.hashCode()) * 31) + this.noExperiencesAvailableInfo.hashCode()) * 31) + this.legalDisclaimer.hashCode()) * 31) + this.experienceLoadError.hashCode()) * 31) + this.backToTopCta.hashCode()) * 31) + this.changeLocationModalTitle.hashCode()) * 31) + this.parksThemeConfig.hashCode()) * 31) + this.bannerContent.hashCode()) * 31) + this.bannerContentUnavailable.hashCode()) * 31) + this.bannerContentNotPurchased.hashCode()) * 31) + this.bannerContentNotPurchasedWithPrice.hashCode()) * 31) + this.bannerContentUnavailableNotPurchased.hashCode()) * 31) + this.tipBoardGeniePlusBannerStates.hashCode()) * 31) + Boolean.hashCode(this.isGeniePlusStaticBannerEnabled)) * 31) + Boolean.hashCode(this.isEnablePreArrivalPlanning)) * 31) + Boolean.hashCode(this.isEnablePremier)) * 31) + this.lightningLaneNavigation.hashCode()) * 31) + this.tipBoardHalfStackContent.hashCode()) * 31) + this.tipBoardBannerV2Content.hashCode()) * 31) + this.lightningLaneToggle.hashCode()) * 31) + this.tipBoardBundleBannerContent.hashCode()) * 31;
        TipBoardBannerBackgroundData tipBoardBannerBackgroundData = this.tipBoardBannerBackgroundColor;
        return ((((((iHashCode + (tipBoardBannerBackgroundData == null ? 0 : tipBoardBannerBackgroundData.hashCode())) * 31) + Boolean.hashCode(this.isBRCBrandingDisplayed)) * 31) + this.tipBoardBrcContent.hashCode()) * 31) + this.screenTitle.hashCode();
    }

    public final boolean isBRCBrandingDisplayed() {
        return this.isBRCBrandingDisplayed;
    }

    public final boolean isEnablePreArrivalPlanning() {
        return this.isEnablePreArrivalPlanning;
    }

    public final boolean isEnablePremier() {
        return this.isEnablePremier;
    }

    public final boolean isGeniePlusStaticBannerEnabled() {
        return this.isGeniePlusStaticBannerEnabled;
    }

    @NotNull
    public String toString() {
        return "OrionTipBoardScreenContent(ptrStates=" + this.ptrStates + ", locationStates=" + this.locationStates + ", entitlementOfferGroupsContent=" + this.entitlementOfferGroupsContent + ", changeLocationCta=" + this.changeLocationCta + ", editSelections=" + this.editSelections + ", noPreferredExperiences=" + this.noPreferredExperiences + ", itemAccessibility=" + this.itemAccessibility + ", experienceLoader=" + this.experienceLoader + ", onboardingSuggestionBox=" + this.onboardingSuggestionBox + ", standByOffer=" + this.standByOffer + ", nextShowOffer=" + this.nextShowOffer + ", virtualQueueOffer=" + this.virtualQueueOffer + ", eaOffer=" + this.eaOffer + ", flexOffer=" + this.flexOffer + ", mobileOrderOffer=" + this.mobileOrderOffer + ", walkUpOffer=" + this.walkUpOffer + ", dineReservationOffer=" + this.dineReservationOffer + ", closedExperienceStates=" + this.closedExperienceStates + ", entitlements=" + this.entitlements + ", moreExperiencesSection=" + this.moreExperiencesSection + ", unavailableExperiencesSection=" + this.unavailableExperiencesSection + ", noExperiencesAvailableInfo=" + this.noExperiencesAvailableInfo + ", legalDisclaimer=" + this.legalDisclaimer + ", experienceLoadError=" + this.experienceLoadError + ", backToTopCta=" + this.backToTopCta + ", changeLocationModalTitle=" + this.changeLocationModalTitle + ", parksThemeConfig=" + this.parksThemeConfig + ", bannerContent=" + this.bannerContent + ", bannerContentUnavailable=" + this.bannerContentUnavailable + ", bannerContentNotPurchased=" + this.bannerContentNotPurchased + ", bannerContentNotPurchasedWithPrice=" + this.bannerContentNotPurchasedWithPrice + ", bannerContentUnavailableNotPurchased=" + this.bannerContentUnavailableNotPurchased + ", tipBoardGeniePlusBannerStates=" + this.tipBoardGeniePlusBannerStates + ", isGeniePlusStaticBannerEnabled=" + this.isGeniePlusStaticBannerEnabled + ", isEnablePreArrivalPlanning=" + this.isEnablePreArrivalPlanning + ", isEnablePremier=" + this.isEnablePremier + ", lightningLaneNavigation=" + this.lightningLaneNavigation + ", tipBoardHalfStackContent=" + this.tipBoardHalfStackContent + ", tipBoardBannerV2Content=" + this.tipBoardBannerV2Content + ", lightningLaneToggle=" + this.lightningLaneToggle + ", tipBoardBundleBannerContent=" + this.tipBoardBundleBannerContent + ", tipBoardBannerBackgroundColor=" + this.tipBoardBannerBackgroundColor + ", isBRCBrandingDisplayed=" + this.isBRCBrandingDisplayed + ", tipBoardBrcContent=" + this.tipBoardBrcContent + ", screenTitle=" + this.screenTitle + ")";
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardPremiumBundleBanner;", "", "banner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaPremiumBundleContent;", "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "showPassBenefitsAccessibility", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaPremiumBundleContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getBanner", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaPremiumBundleContent;", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getShowPassBenefitsAccessibility", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardPremiumBundleBanner {

        @Nullable
        private final TipBoardBundleBannerData banner;

        @NotNull
        private final CtaPremiumBundleContent cta;

        @NotNull
        private final TextWithAccessibility heading;

        @NotNull
        private final String showPassBenefitsAccessibility;

        public TipBoardPremiumBundleBanner(@Nullable TipBoardBundleBannerData tipBoardBundleBannerData, @NotNull CtaPremiumBundleContent ctaPremiumBundleContent, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(ctaPremiumBundleContent, "cta");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
            Intrinsics.checkNotNullParameter(str, "showPassBenefitsAccessibility");
            this.banner = tipBoardBundleBannerData;
            this.cta = ctaPremiumBundleContent;
            this.heading = textWithAccessibility;
            this.showPassBenefitsAccessibility = str;
        }

        public static /* synthetic */ TipBoardPremiumBundleBanner copy$default(TipBoardPremiumBundleBanner tipBoardPremiumBundleBanner, TipBoardBundleBannerData tipBoardBundleBannerData, CtaPremiumBundleContent ctaPremiumBundleContent, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardBundleBannerData = tipBoardPremiumBundleBanner.banner;
            }
            if ((i & 2) != 0) {
                ctaPremiumBundleContent = tipBoardPremiumBundleBanner.cta;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = tipBoardPremiumBundleBanner.heading;
            }
            if ((i & 8) != 0) {
                str = tipBoardPremiumBundleBanner.showPassBenefitsAccessibility;
            }
            return tipBoardPremiumBundleBanner.copy(tipBoardBundleBannerData, ctaPremiumBundleContent, textWithAccessibility, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardBundleBannerData getBanner() {
            return this.banner;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CtaPremiumBundleContent getCta() {
            return this.cta;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getShowPassBenefitsAccessibility() {
            return this.showPassBenefitsAccessibility;
        }

        @NotNull
        public final TipBoardPremiumBundleBanner copy(@Nullable TipBoardBundleBannerData banner, @NotNull CtaPremiumBundleContent cta, @NotNull TextWithAccessibility heading, @NotNull String showPassBenefitsAccessibility) {
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(showPassBenefitsAccessibility, "showPassBenefitsAccessibility");
            return new TipBoardPremiumBundleBanner(banner, cta, heading, showPassBenefitsAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardPremiumBundleBanner)) {
                return false;
            }
            TipBoardPremiumBundleBanner tipBoardPremiumBundleBanner = (TipBoardPremiumBundleBanner) other;
            return Intrinsics.areEqual(this.banner, tipBoardPremiumBundleBanner.banner) && Intrinsics.areEqual(this.cta, tipBoardPremiumBundleBanner.cta) && Intrinsics.areEqual(this.heading, tipBoardPremiumBundleBanner.heading) && Intrinsics.areEqual(this.showPassBenefitsAccessibility, tipBoardPremiumBundleBanner.showPassBenefitsAccessibility);
        }

        @Nullable
        public final TipBoardBundleBannerData getBanner() {
            return this.banner;
        }

        @NotNull
        public final CtaPremiumBundleContent getCta() {
            return this.cta;
        }

        @NotNull
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @NotNull
        public final String getShowPassBenefitsAccessibility() {
            return this.showPassBenefitsAccessibility;
        }

        public int hashCode() {
            TipBoardBundleBannerData tipBoardBundleBannerData = this.banner;
            return ((((((tipBoardBundleBannerData == null ? 0 : tipBoardBundleBannerData.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.showPassBenefitsAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardPremiumBundleBanner(banner=" + this.banner + ", cta=" + this.cta + ", heading=" + this.heading + ", showPassBenefitsAccessibility=" + this.showPassBenefitsAccessibility + ")";
        }

        public /* synthetic */ TipBoardPremiumBundleBanner(TipBoardBundleBannerData tipBoardBundleBannerData, CtaPremiumBundleContent ctaPremiumBundleContent, TextWithAccessibility textWithAccessibility, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(tipBoardBundleBannerData, ctaPremiumBundleContent, textWithAccessibility, (i & 8) != 0 ? "Show Pass Benefits" : str);
        }
    }
}

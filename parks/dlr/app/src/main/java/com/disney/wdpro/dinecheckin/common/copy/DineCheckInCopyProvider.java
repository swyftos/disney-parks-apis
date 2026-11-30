package com.disney.wdpro.dinecheckin.common.copy;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0003\b¾\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH&J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH&J\u0010\u0010Z\u001a\u00020\u000f2\u0006\u0010[\u001a\u00020'H&J\u0010\u0010\\\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\u000fH&J\u0010\u0010c\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020\u000fH&J\u0012\u0010e\u001a\u00020'2\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010Ê\u0001\u001a\u00020\u000f2\u0007\u0010Ë\u0001\u001a\u00020\u000fH&J\u0012\u0010Ø\u0001\u001a\u00020\u000f2\u0007\u0010Ù\u0001\u001a\u00020'H&J\u0012\u0010Ü\u0001\u001a\u00020\u000f2\u0007\u0010Ý\u0001\u001a\u00020'H&J\u0012\u0010Þ\u0001\u001a\u00020\u000f2\u0007\u0010ß\u0001\u001a\u00020'H&J\u001b\u0010à\u0001\u001a\u00020\u000f2\u0007\u0010ß\u0001\u001a\u00020'2\u0007\u0010Ý\u0001\u001a\u00020'H&J\u0012\u0010á\u0001\u001a\u00020\u000f2\u0007\u0010â\u0001\u001a\u00020'H&J\u0012\u0010ã\u0001\u001a\u00020\u000f2\u0007\u0010ä\u0001\u001a\u00020'H&J\u0012\u0010ñ\u0001\u001a\u00020\u000f2\u0007\u0010Ù\u0001\u001a\u00020'H&J\u0012\u0010ú\u0001\u001a\u00020\u000f2\u0007\u0010û\u0001\u001a\u00020'H&J\u0012\u0010ü\u0001\u001a\u00020\u000f2\u0007\u0010ý\u0001\u001a\u00020'H&J\u0012\u0010â\u0002\u001a\u00020\u000f2\u0007\u0010Ù\u0001\u001a\u00020'H&J\u0012\u0010ã\u0002\u001a\u00020\u000f2\u0007\u0010ä\u0002\u001a\u00020\u000fH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0016\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0012\u0010\u0018\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0012\u0010\u001a\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0012\u0010\u001c\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0012\u0010\u001e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R\u0012\u0010 \u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0011R\u0012\u0010\"\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0011R\u0012\u0010$\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0011R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0012\u0010*\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0012\u0010,\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0011R\u0012\u0010.\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0011R\u0012\u00100\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0011R\u0012\u00102\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0011R\u0012\u00104\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0011R\u0012\u00106\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0011R\u0012\u00108\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0011R\u0012\u0010:\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0011R\u0012\u0010<\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0011R\u0012\u0010>\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0011R\u0012\u0010@\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0011R\u0012\u0010B\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0011R\u0012\u0010D\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u0011R\u0012\u0010F\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u0011R\u0012\u0010H\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010)R\u0012\u0010J\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0011R\u0012\u0010L\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0011R\u0012\u0010N\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0011R\u0012\u0010P\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0011R\u0012\u0010R\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0011R\u0012\u0010T\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0011R\u0012\u0010V\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0011R\u0012\u0010X\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u0011R\u0012\u0010\\\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\u0011R\u0012\u0010_\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010\u0011R\u0012\u0010\u0014\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010\u0011R\u0012\u0010f\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010\u0011R\u0012\u0010h\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bi\u0010\u0011R\u0012\u0010j\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010\u0011R\u0012\u0010l\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\u0011R\u0012\u0010n\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u0011R\u0012\u0010p\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u0011R\u0012\u0010r\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u0011R\u0012\u0010t\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u0011R\u0012\u0010v\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010\u0011R\u0012\u0010x\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010\u0011R\u0012\u0010z\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010\u0011R\u0012\u0010|\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010\u0011R\u0012\u0010~\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u0011R\u0014\u0010\u0080\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u0011R\u0014\u0010\u0082\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\u0011R\u0014\u0010\u0084\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\u0011R\u0014\u0010\u0086\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010\u0011R\u0014\u0010\u0088\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010\u0011R\u0014\u0010\u008a\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010\u0011R\u0014\u0010\u008c\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010\u0011R\u0014\u0010\u008e\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010\u0011R\u0014\u0010\u0090\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010\u0011R\u0014\u0010\u0092\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010\u0011R\u0014\u0010\u0094\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010\u0011R\u0014\u0010\u0096\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010\u0011R\u0014\u0010\u0098\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010\u0011R\u0014\u0010\u009a\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010\u0011R\u0014\u0010\u009c\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010\u0011R\u0014\u0010\u009e\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010\u0011R\u0014\u0010 \u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010\u0011R\u0014\u0010¢\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010\u0011R\u0014\u0010¤\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u0011R\u0014\u0010¦\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010\u0011R\u0014\u0010¨\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010\u0011R\u0014\u0010ª\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010\u0011R\u0014\u0010¬\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010\u0011R\u0014\u0010®\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u0011R\u0014\u0010°\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010\u0011R\u0014\u0010²\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u0011R\u0014\u0010´\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010\u0011R\u0014\u0010¶\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u0011R\u0014\u0010¸\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010\u0011R\u0014\u0010º\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010\u0011R\u0014\u0010¼\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010\u0011R\u0014\u0010¾\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010\u0011R\u0014\u0010À\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010\u0011R\u0014\u0010Â\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010\u0011R\u0014\u0010Ä\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010\u0011R\u0014\u0010Æ\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010\u0011R\u0014\u0010È\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010\u0011R\u0014\u0010Ì\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010\u0011R\u0014\u0010Î\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010\u0011R\u0014\u0010Ð\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010\u0011R\u0014\u0010Ò\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010\u0011R\u0014\u0010Ô\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0001\u0010\u0011R\u0014\u0010Ö\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b×\u0001\u0010\u0011R\u0014\u0010Ú\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010\u0011R\u0014\u0010å\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010\u0011R\u0014\u0010ç\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bè\u0001\u0010\u0011R\u0014\u0010é\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bê\u0001\u0010\u0011R\u0014\u0010ë\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bì\u0001\u0010\u0011R\u0014\u0010í\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bî\u0001\u0010\u0011R\u0014\u0010ï\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bð\u0001\u0010\u0011R\u0014\u0010ò\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bó\u0001\u0010\u0011R\u0014\u0010ô\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010\u0011R\u0014\u0010ö\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b÷\u0001\u0010\u0011R\u0014\u0010ø\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bù\u0001\u0010\u0011R\u0014\u0010þ\u0001\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0001\u0010\u0011R\u0014\u0010\u0080\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0002\u0010\u0011R\u0014\u0010\u0082\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0002\u0010\u0011R\u0014\u0010\u0084\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010\u0011R\u0014\u0010\u0086\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u0010\u0011R\u0014\u0010\u0088\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010\u0011R\u0014\u0010\u008a\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010\u0011R\u0014\u0010\u008c\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0002\u0010\u0011R\u0014\u0010\u008e\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0002\u0010\u0011R\u0014\u0010\u0090\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0002\u0010\u0011R\u0014\u0010\u0092\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010\u0011R\u0014\u0010\u0094\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0002\u0010\u0011R\u0014\u0010\u0096\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0002\u0010\u0011R\u0014\u0010\u0098\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0002\u0010\u0011R\u0014\u0010\u009a\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0002\u0010\u0011R\u0014\u0010\u009c\u0002\u001a\u00020'X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0002\u0010)R\u0014\u0010\u009e\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0002\u0010\u0011R\u0014\u0010 \u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¡\u0002\u0010\u0011R\u0014\u0010¢\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b£\u0002\u0010\u0011R\u0014\u0010¤\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¥\u0002\u0010\u0011R\u0014\u0010¦\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b§\u0002\u0010\u0011R\u0014\u0010¨\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b©\u0002\u0010\u0011R\u0014\u0010ª\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b«\u0002\u0010\u0011R\u0014\u0010¬\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0002\u0010\u0011R\u0014\u0010®\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¯\u0002\u0010\u0011R\u0014\u0010°\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b±\u0002\u0010\u0011R\u0014\u0010²\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b³\u0002\u0010\u0011R\u0014\u0010´\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bµ\u0002\u0010\u0011R\u0014\u0010¶\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b·\u0002\u0010\u0011R\u0014\u0010¸\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¹\u0002\u0010\u0011R\u0014\u0010º\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b»\u0002\u0010\u0011R\u0014\u0010¼\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b½\u0002\u0010\u0011R\u0014\u0010¾\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b¿\u0002\u0010\u0011R\u0014\u0010À\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0002\u0010\u0011R\u0014\u0010Â\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0002\u0010\u0011R\u0014\u0010Ä\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0002\u0010\u0011R\u0014\u0010Æ\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0002\u0010\u0011R\u0014\u0010È\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0002\u0010\u0011R\u0014\u0010Ê\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bË\u0002\u0010\u0011R\u0014\u0010Ì\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0002\u0010\u0011R\u0014\u0010Î\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0002\u0010\u0011R\u0014\u0010Ð\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0002\u0010\u0011R\u0014\u0010Ò\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0002\u0010\u0011R\u0014\u0010Ô\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0002\u0010\u0011R\u0014\u0010Ö\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\b×\u0002\u0010\u0011R\u0014\u0010Ø\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0002\u0010\u0011R\u0014\u0010Ú\u0002\u001a\u00020'X¦\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0002\u0010)R\u0014\u0010Ü\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0002\u0010\u0011R\u0014\u0010Þ\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bß\u0002\u0010\u0011R\u0014\u0010à\u0002\u001a\u00020\u000fX¦\u0004¢\u0006\u0007\u001a\u0005\bá\u0002\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006å\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "", "locationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "getLocationSettings", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "setLocationSettings", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;)V", "waitTimesResponse", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "getWaitTimesResponse", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "setWaitTimesResponse", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;)V", "walkUpReservationRequiredAffiliationButton", "", "getWalkUpReservationRequiredAffiliationButton", "()Ljava/lang/String;", "walkUpReservationRequiredAffiliationTitle", CheckInServiceConstantsKt.PROPERTY_TITLE, "walkUpReservationRequiredAffiliationMessage", "message", "walkUpCancelAlertTitle", "getWalkUpCancelAlertTitle", "walkUpCancelAlertMessage", "getWalkUpCancelAlertMessage", "walkUpCancelAlertPositiveOption", "getWalkUpCancelAlertPositiveOption", "walkUpCancelAlertPositiveOptionAccessibility", "getWalkUpCancelAlertPositiveOptionAccessibility", "walkUpCancelAlertNegativeOption", "getWalkUpCancelAlertNegativeOption", "walkUpCancelAlertNegativeOptionAccessibility", "getWalkUpCancelAlertNegativeOptionAccessibility", "walkUpCancelErrorBannerTitle", "getWalkUpCancelErrorBannerTitle", "walkUpCancelErrorBannerMessage", "getWalkUpCancelErrorBannerMessage", "waitTimeDefaultPartySize", "", "getWaitTimeDefaultPartySize", "()I", "waitTimeIdleTimeInMinutes", "getWaitTimeIdleTimeInMinutes", "waitTimeJoinTheWalkUpListTitle", "getWaitTimeJoinTheWalkUpListTitle", "waitTimeJoinTheWalkUpListSubTitle", "getWaitTimeJoinTheWalkUpListSubTitle", "waitTimeStepperTitle", "getWaitTimeStepperTitle", "waitTimeStepperSubTitle", "getWaitTimeStepperSubTitle", "waitTimeStepperPartySizeMaxWarning", "getWaitTimeStepperPartySizeMaxWarning", "waitTimeEstimatedText", "getWaitTimeEstimatedText", "waitTimeEstimatedUnit", "getWaitTimeEstimatedUnit", "waitTimeNoteLabel", "getWaitTimeNoteLabel", "waitTimeNoteText", "getWaitTimeNoteText", "waitTimeContinueCTA", "getWaitTimeContinueCTA", "waitTimeErrorCloseCTA", "getWaitTimeErrorCloseCTA", "waitTimeErrorViewMoreRestaurantsCTA", "getWaitTimeErrorViewMoreRestaurantsCTA", "walkUpReservationTooFarAlertTitle", "getWalkUpReservationTooFarAlertTitle", "walkUpReservationTooFarAlertMessage", "getWalkUpReservationTooFarAlertMessage", "maxWaitTimeInMinutes", "getMaxWaitTimeInMinutes", "walkUpErrorLocationClosedTitle", "getWalkUpErrorLocationClosedTitle", "walkUpErrorLocationClosedMessage", "getWalkUpErrorLocationClosedMessage", "walkUpErrorDisabledTitle", "getWalkUpErrorDisabledTitle", "walkUpErrorDisabledMessage", "getWalkUpErrorDisabledMessage", "walkUpErrorGenericTitle", "getWalkUpErrorGenericTitle", "walkUpErrorGenericMessage", "getWalkUpErrorGenericMessage", "alreadyOnTheListTitle", "getAlreadyOnTheListTitle", "alreadyOnTheListMessage", "getAlreadyOnTheListMessage", "formatBasedOnPartySize", "partySize", "formatMin", "time", "getFormatMin", "restaurantNotOperatingText", "getRestaurantNotOperatingText", "getWalkUpReservationRequiredAffiliationTitle", "getWalkUpReservationRequiredAffiliationMessage", "getPartyMaxErrorTextAccessibility", "partyMaxErrorText", "getMaxPartySize", "locationServicesDisabledSubtitle", "getLocationServicesDisabledSubtitle", "locationServicesDisabledTitle", "getLocationServicesDisabledTitle", "conflictScreenTitle", "getConflictScreenTitle", "conflictScreenSubtitle", "getConflictScreenSubtitle", "conflictScreenSeparator", "getConflictScreenSeparator", "walkUpErrorCapacityErrorTitle", "getWalkUpErrorCapacityErrorTitle", "walkUpErrorCapacityErrorMessage", "getWalkUpErrorCapacityErrorMessage", "maxWaitTimeErrorText", "getMaxWaitTimeErrorText", "errorTitle", "getErrorTitle", "checkInUnavailable", "getCheckInUnavailable", "checkInErrorTitle", "getCheckInErrorTitle", "checkInErrorMessage", "getCheckInErrorMessage", "checkInNotAllowedAlertTitle", "getCheckInNotAllowedAlertTitle", "checkInNotAllowedAlertMessage", "getCheckInNotAllowedAlertMessage", "startCheckInCTA", "getStartCheckInCTA", "preciseLocationRequiredHeader", "getPreciseLocationRequiredHeader", "preciseLocationRequiredTitle", "getPreciseLocationRequiredTitle", "preciseLocationRequiredSubTitle", "getPreciseLocationRequiredSubTitle", "preciseLocationRequiredCta", "getPreciseLocationRequiredCta", "locationPermissionDeniedTitle", "getLocationPermissionDeniedTitle", "locationPermissionDeniedMessage", "getLocationPermissionDeniedMessage", "locationPermissionDeniedSettingsDialogTitle", "getLocationPermissionDeniedSettingsDialogTitle", "locationPermissionDeniedSettingsDialogMessage", "getLocationPermissionDeniedSettingsDialogMessage", "locationPermissionDeniedSettingsPositiveButton", "getLocationPermissionDeniedSettingsPositiveButton", "locationPermissionDeniedSettingsNegativeButton", "getLocationPermissionDeniedSettingsNegativeButton", "locationPermissionDisabledHeader", "getLocationPermissionDisabledHeader", "checkInLocationPermissionDisabledMessage", "getCheckInLocationPermissionDisabledMessage", "contactTitle", "getContactTitle", "contactSectionHeader", "getContactSectionHeader", "contactSectionFirstName", "getContactSectionFirstName", "contactSectionLastName", "getContactSectionLastName", "invalidPhoneNumberErrorMessage", "getInvalidPhoneNumberErrorMessage", "notificationsModuleTitle", "getNotificationsModuleTitle", "notificationsModuleNotificationsEnabledReminder", "getNotificationsModuleNotificationsEnabledReminder", "notificationsModuleNotificationsEnabledIcon", "getNotificationsModuleNotificationsEnabledIcon", "notificationsModuleSmsReminder", "getNotificationsModuleSmsReminder", "notificationsModuleSmsIcon", "getNotificationsModuleSmsIcon", "notificationsModuleSmsDisclaimer", "getNotificationsModuleSmsDisclaimer", "notificationsModulePrivacyRights", "getNotificationsModulePrivacyRights", "submitHalfStackMessage", "getSubmitHalfStackMessage", "submitHalfStackConfirmCTA", "getSubmitHalfStackConfirmCTA", "submitHalfStackCancelCTA", "getSubmitHalfStackCancelCTA", "submitButtonText", "getSubmitButtonText", "next", "getNext", "skip", "getSkip", "continueCta", "getContinueCta", "viewedStatus", "getViewedStatus", "edit", "getEdit", "view", "getView", "editCtaAccessibility", "getEditCtaAccessibility", "viewCtaAccessibility", "header", "regexUSPhone", "getRegexUSPhone", "noPrefix", "getNoPrefix", "checkInTimeSubtitle", "getCheckInTimeSubtitle", "walkUpTimeSubtitle", "getWalkUpTimeSubtitle", "checkInScreenTitle", "getCheckInScreenTitle", "walkUpListScreenTitle", "getWalkUpListScreenTitle", "getWaitTimeString", "waitTime", "increasePartySizeSingularDisclaimerText", "getIncreasePartySizeSingularDisclaimerText", "increasePartySizeDisclaimerText", "additionalGuest", "increasePartySizeOneGuestDisclaimerText", "originalPartySize", "increasePartySizeDefaultDisclaimerText", "walkupPartyMixAddGuestsDisclaimer", "maxPartySize", "getGratuityWarning", "gratuityLimit", "defaultGratuityWarning", "getDefaultGratuityWarning", "viewMenuCta", "getViewMenuCta", "viewMenuCtaAccessibility", "getViewMenuCtaAccessibility", "checkInConfirmationMessage", "getCheckInConfirmationMessage", "walkUpConfirmationMessage", "getWalkUpConfirmationMessage", "confirmationSubHeader", "getConfirmationSubHeader", "confirmationWaitTimeString", "checkInReservationTimeSubtitle", "getCheckInReservationTimeSubtitle", "walkUpMealPeriodWarning", "getWalkUpMealPeriodWarning", "removeFromListButtonText", "getRemoveFromListButtonText", "doneButtonText", "getDoneButtonText", "getWaitTimeDecrease", "waitTimeDecrease", "getWaitTimeIncrease", "waitTimeIncrease", "textMessageWarning", "getTextMessageWarning", "textAndNotificationWarning", "getTextAndNotificationWarning", "notificationWarning", "getNotificationWarning", "noTextOrNotificationWarning", "getNoTextOrNotificationWarning", "checkInConfirmationScreenHeader", "getCheckInConfirmationScreenHeader", "walkUpConfirmationScreenHeader", "getWalkUpConfirmationScreenHeader", "checkInLoadingText", "getCheckInLoadingText", "waitTimesIconClock", "getWaitTimesIconClock", "waitTimesIconDining", "getWaitTimesIconDining", "getGenericSubmitErrorTitle", "getGetGenericSubmitErrorTitle", "getGenericSubmitErrorMessage", "getGetGenericSubmitErrorMessage", "getLocationClosedSubmitErrorTitle", "getGetLocationClosedSubmitErrorTitle", "getLocationClosedSubmitErrorMessage", "getGetLocationClosedSubmitErrorMessage", "getCheckInSubmitErrorTitle", "getGetCheckInSubmitErrorTitle", "getCheckInSubmitErrorMessage", "getGetCheckInSubmitErrorMessage", "maxDistanceInMeters", "getMaxDistanceInMeters", "accessibilityFormatAlert", "getAccessibilityFormatAlert", "accessibilityFormatHeading", "getAccessibilityFormatHeading", "noNearRestaurants", "getNoNearRestaurants", "noOtherRestaurants", "getNoOtherRestaurants", "detailBaseParty", "getDetailBaseParty", "close", "getClose", "viewMoreRestaurants", "getViewMoreRestaurants", "walkUpListLoadingMessage", "getWalkUpListLoadingMessage", "walkUpListUnavailableTitle", "getWalkUpListUnavailableTitle", "walkUpListUnavailableMessage", "getWalkUpListUnavailableMessage", "resultTitleWalkUpList", "getResultTitleWalkUpList", "walkUpListScreenHeader", "getWalkUpListScreenHeader", "walkUpErrorMessage", "getWalkUpErrorMessage", "walkUpErrorTitle", "getWalkUpErrorTitle", "nearMeLocationsSectionHeader", "getNearMeLocationsSectionHeader", "otherLocationsSectionHeader", "getOtherLocationsSectionHeader", "availableToJoinSectionHeader", "getAvailableToJoinSectionHeader", "tooFarAwaySectionHeader", "getTooFarAwaySectionHeader", "unavailableSectionHeader", "getUnavailableSectionHeader", "walkUpListFooterDisclaimer", "getWalkUpListFooterDisclaimer", "walkUpReservationTooFarAlertButton", "getWalkUpReservationTooFarAlertButton", "walkUpReservationTooFarMessage", "getWalkUpReservationTooFarMessage", "walkUpReservationTooFarMessageAccessibility", "getWalkUpReservationTooFarMessageAccessibility", "walkUpReservationUnavailableMessage", "getWalkUpReservationUnavailableMessage", "walkUpReservationUnavailableMessageAccessibility", "getWalkUpReservationUnavailableMessageAccessibility", "locationServicesDisabledScreenTitle", "getLocationServicesDisabledScreenTitle", "accessibilityDollarSignSingular", "getAccessibilityDollarSignSingular", "accessibilityDollarSignPlural", "getAccessibilityDollarSignPlural", "walkUpErrorJoinCapacityErrorTitle", "getWalkUpErrorJoinCapacityErrorTitle", "walkUpErrorJoinCapacityErrorMessage", "getWalkUpErrorJoinCapacityErrorMessage", "defaultPartySize", "getDefaultPartySize", "estimatedWaitTimeNow", "getEstimatedWaitTimeNow", "preCheckInLoadingMessage", "getPreCheckInLoadingMessage", "cardCancelWalUpCta", "getCardCancelWalUpCta", "cardReservationWaitTime", "cardReservationCreatedDateTime", "dateTime", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineCheckInCopyProvider {
    @NotNull
    String cardReservationCreatedDateTime(@NotNull String dateTime);

    @NotNull
    String cardReservationWaitTime(int waitTime);

    @NotNull
    String confirmationWaitTimeString(int waitTime);

    @NotNull
    String formatBasedOnPartySize(int partySize);

    @NotNull
    String formatMin(@NotNull String time);

    @NotNull
    String getAccessibilityDollarSignPlural();

    @NotNull
    String getAccessibilityDollarSignSingular();

    @NotNull
    String getAccessibilityFormatAlert();

    @NotNull
    String getAccessibilityFormatHeading();

    @NotNull
    String getAlreadyOnTheListMessage();

    @NotNull
    String getAlreadyOnTheListTitle();

    @NotNull
    String getAvailableToJoinSectionHeader();

    @NotNull
    String getCardCancelWalUpCta();

    @NotNull
    String getCheckInConfirmationMessage();

    @NotNull
    String getCheckInConfirmationScreenHeader();

    @NotNull
    String getCheckInErrorMessage();

    @NotNull
    String getCheckInErrorTitle();

    @NotNull
    String getCheckInLoadingText();

    @NotNull
    String getCheckInLocationPermissionDisabledMessage();

    @NotNull
    String getCheckInNotAllowedAlertMessage();

    @NotNull
    String getCheckInNotAllowedAlertTitle();

    @NotNull
    String getCheckInReservationTimeSubtitle();

    @NotNull
    String getCheckInScreenTitle();

    @NotNull
    String getCheckInTimeSubtitle();

    @NotNull
    String getCheckInUnavailable();

    @NotNull
    String getClose();

    @NotNull
    String getConfirmationSubHeader();

    @NotNull
    String getConflictScreenSeparator();

    @NotNull
    String getConflictScreenSubtitle();

    @NotNull
    String getConflictScreenTitle();

    @NotNull
    String getContactSectionFirstName();

    @NotNull
    String getContactSectionHeader();

    @NotNull
    String getContactSectionLastName();

    @NotNull
    String getContactTitle();

    @NotNull
    String getContinueCta();

    @NotNull
    String getDefaultGratuityWarning();

    int getDefaultPartySize();

    @NotNull
    String getDetailBaseParty();

    @NotNull
    String getDoneButtonText();

    @NotNull
    String getEdit();

    @NotNull
    String getEditCtaAccessibility();

    @NotNull
    String getErrorTitle();

    @NotNull
    String getEstimatedWaitTimeNow();

    @NotNull
    String getFormatMin();

    @NotNull
    String getGetCheckInSubmitErrorMessage();

    @NotNull
    String getGetCheckInSubmitErrorTitle();

    @NotNull
    String getGetGenericSubmitErrorMessage();

    @NotNull
    String getGetGenericSubmitErrorTitle();

    @NotNull
    String getGetLocationClosedSubmitErrorMessage();

    @NotNull
    String getGetLocationClosedSubmitErrorTitle();

    @NotNull
    String getGratuityWarning(int gratuityLimit);

    @NotNull
    String getIncreasePartySizeSingularDisclaimerText();

    @NotNull
    String getInvalidPhoneNumberErrorMessage();

    @NotNull
    String getLocationPermissionDeniedMessage();

    @NotNull
    String getLocationPermissionDeniedSettingsDialogMessage();

    @NotNull
    String getLocationPermissionDeniedSettingsDialogTitle();

    @NotNull
    String getLocationPermissionDeniedSettingsNegativeButton();

    @NotNull
    String getLocationPermissionDeniedSettingsPositiveButton();

    @NotNull
    String getLocationPermissionDeniedTitle();

    @NotNull
    String getLocationPermissionDisabledHeader();

    @NotNull
    String getLocationServicesDisabledScreenTitle();

    @NotNull
    String getLocationServicesDisabledSubtitle();

    @NotNull
    String getLocationServicesDisabledTitle();

    @Nullable
    LocationSettingsResponse getLocationSettings();

    int getMaxDistanceInMeters();

    int getMaxPartySize(@Nullable WaitTimesResponse waitTimesResponse);

    @NotNull
    String getMaxWaitTimeErrorText();

    int getMaxWaitTimeInMinutes();

    @NotNull
    String getNearMeLocationsSectionHeader();

    @NotNull
    String getNext();

    @NotNull
    String getNoNearRestaurants();

    @NotNull
    String getNoOtherRestaurants();

    @NotNull
    String getNoPrefix();

    @NotNull
    String getNoTextOrNotificationWarning();

    @NotNull
    String getNotificationWarning();

    @NotNull
    String getNotificationsModuleNotificationsEnabledIcon();

    @NotNull
    String getNotificationsModuleNotificationsEnabledReminder();

    @NotNull
    String getNotificationsModulePrivacyRights();

    @NotNull
    String getNotificationsModuleSmsDisclaimer();

    @NotNull
    String getNotificationsModuleSmsIcon();

    @NotNull
    String getNotificationsModuleSmsReminder();

    @NotNull
    String getNotificationsModuleTitle();

    @NotNull
    String getOtherLocationsSectionHeader();

    @NotNull
    String getPartyMaxErrorTextAccessibility(@NotNull String partyMaxErrorText);

    @NotNull
    String getPreCheckInLoadingMessage();

    @NotNull
    String getPreciseLocationRequiredCta();

    @NotNull
    String getPreciseLocationRequiredHeader();

    @NotNull
    String getPreciseLocationRequiredSubTitle();

    @NotNull
    String getPreciseLocationRequiredTitle();

    @NotNull
    String getRegexUSPhone();

    @NotNull
    String getRemoveFromListButtonText();

    @NotNull
    String getRestaurantNotOperatingText();

    @NotNull
    String getResultTitleWalkUpList();

    @NotNull
    String getSkip();

    @NotNull
    String getStartCheckInCTA();

    @NotNull
    String getSubmitButtonText();

    @NotNull
    String getSubmitHalfStackCancelCTA();

    @NotNull
    String getSubmitHalfStackConfirmCTA();

    @NotNull
    String getSubmitHalfStackMessage();

    @NotNull
    String getTextAndNotificationWarning();

    @NotNull
    String getTextMessageWarning();

    @NotNull
    String getTooFarAwaySectionHeader();

    @NotNull
    String getUnavailableSectionHeader();

    @NotNull
    String getView();

    @NotNull
    String getViewMenuCta();

    @NotNull
    String getViewMenuCtaAccessibility();

    @NotNull
    String getViewMoreRestaurants();

    @NotNull
    String getViewedStatus();

    @NotNull
    String getWaitTimeContinueCTA();

    @NotNull
    String getWaitTimeDecrease(int waitTimeDecrease);

    int getWaitTimeDefaultPartySize();

    @NotNull
    String getWaitTimeErrorCloseCTA();

    @NotNull
    String getWaitTimeErrorViewMoreRestaurantsCTA();

    @NotNull
    String getWaitTimeEstimatedText();

    @NotNull
    String getWaitTimeEstimatedUnit();

    int getWaitTimeIdleTimeInMinutes();

    @NotNull
    String getWaitTimeIncrease(int waitTimeIncrease);

    @NotNull
    String getWaitTimeJoinTheWalkUpListSubTitle();

    @NotNull
    String getWaitTimeJoinTheWalkUpListTitle();

    @NotNull
    String getWaitTimeNoteLabel();

    @NotNull
    String getWaitTimeNoteText();

    @NotNull
    String getWaitTimeStepperPartySizeMaxWarning();

    @NotNull
    String getWaitTimeStepperSubTitle();

    @NotNull
    String getWaitTimeStepperTitle();

    @NotNull
    String getWaitTimeString(int waitTime);

    @NotNull
    String getWaitTimesIconClock();

    @NotNull
    String getWaitTimesIconDining();

    @Nullable
    WaitTimesResponse getWaitTimesResponse();

    @NotNull
    String getWalkUpCancelAlertMessage();

    @NotNull
    String getWalkUpCancelAlertNegativeOption();

    @NotNull
    String getWalkUpCancelAlertNegativeOptionAccessibility();

    @NotNull
    String getWalkUpCancelAlertPositiveOption();

    @NotNull
    String getWalkUpCancelAlertPositiveOptionAccessibility();

    @NotNull
    String getWalkUpCancelAlertTitle();

    @NotNull
    String getWalkUpCancelErrorBannerMessage();

    @NotNull
    String getWalkUpCancelErrorBannerTitle();

    @NotNull
    String getWalkUpConfirmationMessage();

    @NotNull
    String getWalkUpConfirmationScreenHeader();

    @NotNull
    String getWalkUpErrorCapacityErrorMessage();

    @NotNull
    String getWalkUpErrorCapacityErrorTitle();

    @NotNull
    String getWalkUpErrorDisabledMessage();

    @NotNull
    String getWalkUpErrorDisabledTitle();

    @NotNull
    String getWalkUpErrorGenericMessage();

    @NotNull
    String getWalkUpErrorGenericTitle();

    @NotNull
    String getWalkUpErrorJoinCapacityErrorMessage();

    @NotNull
    String getWalkUpErrorJoinCapacityErrorTitle();

    @NotNull
    String getWalkUpErrorLocationClosedMessage();

    @NotNull
    String getWalkUpErrorLocationClosedTitle();

    @NotNull
    String getWalkUpErrorMessage();

    @NotNull
    String getWalkUpErrorTitle();

    @NotNull
    String getWalkUpListFooterDisclaimer();

    @NotNull
    String getWalkUpListLoadingMessage();

    @NotNull
    String getWalkUpListScreenHeader();

    @NotNull
    String getWalkUpListScreenTitle();

    @NotNull
    String getWalkUpListUnavailableMessage();

    @NotNull
    String getWalkUpListUnavailableTitle();

    @NotNull
    String getWalkUpMealPeriodWarning();

    @NotNull
    String getWalkUpReservationRequiredAffiliationButton();

    @NotNull
    String getWalkUpReservationRequiredAffiliationMessage();

    @NotNull
    String getWalkUpReservationRequiredAffiliationTitle();

    @NotNull
    String getWalkUpReservationTooFarAlertButton();

    @NotNull
    String getWalkUpReservationTooFarAlertMessage();

    @NotNull
    String getWalkUpReservationTooFarAlertTitle();

    @NotNull
    String getWalkUpReservationTooFarMessage();

    @NotNull
    String getWalkUpReservationTooFarMessageAccessibility();

    @NotNull
    String getWalkUpReservationUnavailableMessage();

    @NotNull
    String getWalkUpReservationUnavailableMessageAccessibility();

    @NotNull
    String getWalkUpTimeSubtitle();

    @NotNull
    String increasePartySizeDefaultDisclaimerText(int originalPartySize, int additionalGuest);

    @NotNull
    String increasePartySizeDisclaimerText(int additionalGuest);

    @NotNull
    String increasePartySizeOneGuestDisclaimerText(int originalPartySize);

    void setLocationSettings(@Nullable LocationSettingsResponse locationSettingsResponse);

    void setWaitTimesResponse(@Nullable WaitTimesResponse waitTimesResponse);

    @NotNull
    String viewCtaAccessibility(@NotNull String header);

    @NotNull
    String walkUpReservationRequiredAffiliationMessage(@Nullable String message);

    @NotNull
    String walkUpReservationRequiredAffiliationTitle(@Nullable String title);

    @NotNull
    String walkupPartyMixAddGuestsDisclaimer(int maxPartySize);
}

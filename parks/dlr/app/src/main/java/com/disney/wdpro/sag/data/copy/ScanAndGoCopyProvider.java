package com.disney.wdpro.sag.data.copy;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0003\bö\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0019\u0010\u0010J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001a\u0010\u0010J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001b\u0010\u0010J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001c\u0010\u0010J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\nJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u0006J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\nJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010\u0006J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010\nJ\u001f\u0010)\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0002H&¢\u0006\u0004\b,\u0010\u0006J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040-H&¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0002H&¢\u0006\u0004\b0\u0010\u0006J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0004H&¢\u0006\u0004\b2\u0010\nJ\u0017\u00103\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0004H&¢\u0006\u0004\b3\u0010\nJ\u0019\u00105\u001a\u00020\u00042\b\b\u0001\u00104\u001a\u00020\u0002H&¢\u0006\u0004\b5\u0010\u0006J\u0017\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H&¢\u0006\u0004\b7\u0010\nJ\u0017\u00108\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0002H&¢\u0006\u0004\b8\u0010\u0006J\u001f\u0010:\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u0002H&¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00040-H&¢\u0006\u0004\b<\u0010/J\u001f\u0010=\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u0002H&¢\u0006\u0004\b=\u0010;J\u001f\u0010>\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u0002H&¢\u0006\u0004\b>\u0010;J\u0019\u0010?\u001a\u0004\u0018\u00010\u00042\u0006\u0010+\u001a\u00020\u0002H&¢\u0006\u0004\b?\u0010\u0006J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0002H&¢\u0006\u0004\b@\u0010\u0006J\u000f\u0010A\u001a\u00020\u0004H&¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u00042\b\u0010C\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\bD\u0010\nJ\u0017\u0010E\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0004H&¢\u0006\u0004\bE\u0010\nJ\u0017\u0010G\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H&¢\u0006\u0004\bG\u0010\nJ/\u0010K\u001a\u0004\u0018\u00010\u00042\b\u0010H\u001a\u0004\u0018\u00010\u00042\b\u0010I\u001a\u0004\u0018\u00010\u00042\b\u0010J\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010BR\u0014\u0010P\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010BR\u0014\u0010R\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010BR\u0014\u0010T\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010BR\u0014\u0010V\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010BR\u0014\u0010X\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010BR\u0014\u0010Z\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010BR\u0014\u0010\\\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010BR\u0014\u0010^\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010BR\u0014\u0010`\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010BR\u0014\u0010b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010BR\u0014\u0010d\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010BR\u0014\u0010f\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010BR\u0014\u0010h\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010BR\u0014\u0010j\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bi\u0010BR\u0016\u0010l\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010BR\u0014\u0010n\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010BR\u0014\u0010p\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010BR\u0014\u0010r\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010BR\u0014\u0010t\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010BR\u0014\u0010v\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010BR\u0014\u0010x\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010BR\u0014\u0010z\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010BR\u0014\u0010|\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010BR\u0014\u0010~\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010BR\u0015\u0010\u0080\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010BR\u0016\u0010\u0082\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010BR\u0016\u0010\u0084\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010BR\u0016\u0010\u0086\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010BR\u0016\u0010\u0088\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010BR\u0016\u0010\u008a\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010BR\u0016\u0010\u008c\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010BR\u0016\u0010\u008e\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010BR\u0016\u0010\u0090\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010BR\u0016\u0010\u0092\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010BR\u0016\u0010\u0094\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010BR\u0016\u0010\u0096\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010BR\u0016\u0010\u0098\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010BR\u0016\u0010\u009a\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010BR\u0016\u0010\u009c\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010BR\u0016\u0010\u009e\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010BR\u0016\u0010 \u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010BR\u0016\u0010¢\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010BR\u0016\u0010¤\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010BR\u0016\u0010¦\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010BR\u0016\u0010¨\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010BR\u0016\u0010ª\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010BR\u0016\u0010¬\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010BR\u0016\u0010®\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010BR\u0016\u0010°\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010BR\u0016\u0010²\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010BR\u0016\u0010´\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010BR\u0016\u0010¶\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010BR\u0016\u0010¸\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010BR\u0016\u0010º\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010BR\u0016\u0010¼\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010BR\u0016\u0010¾\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010BR\u0016\u0010À\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010BR\u0016\u0010Â\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010BR\u0016\u0010Ä\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010BR\u0016\u0010Æ\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010BR\u0016\u0010È\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010BR\u0016\u0010Ê\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010BR\u0016\u0010Ì\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010BR\u0016\u0010Î\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010BR\u0016\u0010Ð\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010BR\u0016\u0010Ò\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010BR\u0016\u0010Ô\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010BR\u0016\u0010Ö\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0001\u0010BR\u0016\u0010Ø\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b×\u0001\u0010BR\u0016\u0010Ú\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010BR\u0016\u0010Ü\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010BR\u0016\u0010Þ\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010BR\u0016\u0010à\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bß\u0001\u0010BR\u0016\u0010â\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bá\u0001\u0010BR\u0016\u0010ä\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bã\u0001\u0010BR\u0016\u0010æ\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bå\u0001\u0010BR\u0016\u0010è\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bç\u0001\u0010BR\u0016\u0010ê\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bé\u0001\u0010BR\u0016\u0010ì\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u0010BR\u0016\u0010î\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bí\u0001\u0010BR\u0016\u0010ð\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bï\u0001\u0010BR\u0016\u0010ò\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bñ\u0001\u0010BR\u0016\u0010ô\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bó\u0001\u0010BR\u0016\u0010ö\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010BR\u0016\u0010ø\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b÷\u0001\u0010BR\u0016\u0010ú\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bù\u0001\u0010BR\u0016\u0010ü\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bû\u0001\u0010BR\u0016\u0010þ\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bý\u0001\u0010BR\u0016\u0010\u0080\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0001\u0010BR\u0016\u0010\u0082\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0002\u0010BR\u0016\u0010\u0084\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0002\u0010BR\u0016\u0010\u0086\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010BR\u0016\u0010\u0088\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u0010BR\u0016\u0010\u008a\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010BR\u0016\u0010\u008c\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010BR\u0016\u0010\u008e\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0002\u0010BR\u0016\u0010\u0090\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0002\u0010BR\u0016\u0010\u0092\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0002\u0010BR\u0016\u0010\u0094\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010BR\u0016\u0010\u0096\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0002\u0010BR\u0016\u0010\u0098\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0002\u0010BR\u0016\u0010\u009a\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0002\u0010BR\u0016\u0010\u009c\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0002\u0010BR\u0016\u0010\u009e\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0002\u0010BR\u0016\u0010 \u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0002\u0010BR\u0016\u0010¢\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¡\u0002\u0010BR\u0016\u0010¤\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b£\u0002\u0010BR\u0016\u0010¦\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¥\u0002\u0010BR\u0016\u0010¨\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b§\u0002\u0010BR\u0016\u0010ª\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b©\u0002\u0010BR\u0016\u0010¬\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b«\u0002\u0010BR\u0016\u0010®\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0002\u0010BR\u0016\u0010°\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¯\u0002\u0010BR\u0016\u0010²\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b±\u0002\u0010BR\u0016\u0010´\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b³\u0002\u0010BR\u0016\u0010¶\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bµ\u0002\u0010BR\u0016\u0010¸\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b·\u0002\u0010BR\u0016\u0010º\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¹\u0002\u0010BR\u0016\u0010¼\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b»\u0002\u0010BR\u0016\u0010¾\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b½\u0002\u0010BR\u0016\u0010À\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¿\u0002\u0010BR\u0016\u0010Â\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0002\u0010BR\u0016\u0010Ä\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0002\u0010BR\u0016\u0010Æ\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0002\u0010BR\u0016\u0010È\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0002\u0010BR\u0016\u0010Ê\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0002\u0010BR\u0016\u0010Ì\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bË\u0002\u0010BR\u0016\u0010Î\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0002\u0010BR\u0016\u0010Ð\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0002\u0010BR\u0016\u0010Ò\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0002\u0010BR\u0018\u0010Ô\u0002\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0002\u0010BR\u0016\u0010Ö\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0002\u0010BR\u0016\u0010Ø\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b×\u0002\u0010BR\u0016\u0010Ú\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0002\u0010BR\u0016\u0010Ü\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0002\u0010BR\u0016\u0010Þ\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0002\u0010BR\u0016\u0010à\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bß\u0002\u0010BR\u0016\u0010â\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bá\u0002\u0010BR\u0016\u0010ä\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bã\u0002\u0010BR\u0016\u0010æ\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bå\u0002\u0010BR\u0016\u0010è\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bç\u0002\u0010BR\u0016\u0010ê\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bé\u0002\u0010BR\u0016\u0010ì\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bë\u0002\u0010BR\u0016\u0010î\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bí\u0002\u0010BR\u0016\u0010ð\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bï\u0002\u0010BR\u0016\u0010ò\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bñ\u0002\u0010BR\u0016\u0010ô\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bó\u0002\u0010BR\u0016\u0010ö\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bõ\u0002\u0010BR\u0016\u0010ø\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b÷\u0002\u0010BR\u0016\u0010ú\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bù\u0002\u0010BR\u0016\u0010ü\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bû\u0002\u0010BR\u0016\u0010þ\u0002\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bý\u0002\u0010BR\u0016\u0010\u0080\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0002\u0010BR\u0016\u0010\u0082\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0003\u0010BR\u0016\u0010\u0084\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0003\u0010BR\u0016\u0010\u0086\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0003\u0010BR\u0016\u0010\u0088\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0003\u0010BR\u0016\u0010\u008a\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0003\u0010BR\u0016\u0010\u008c\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0003\u0010BR\u0016\u0010\u008e\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0003\u0010BR\u0016\u0010\u0090\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0003\u0010BR\u0016\u0010\u0092\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0003\u0010BR\u0016\u0010\u0094\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0003\u0010BR\u0016\u0010\u0096\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0003\u0010BR\u0016\u0010\u0098\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0003\u0010BR\u0016\u0010\u009a\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0003\u0010BR\u0016\u0010\u009c\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0003\u0010BR\u0016\u0010\u009e\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0003\u0010BR\u0016\u0010 \u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0003\u0010BR\u0016\u0010¢\u0003\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b¡\u0003\u0010Bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006£\u0003À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "", "", "quantity", "", "bagMaxQuantityReachedMessage", "(I)Ljava/lang/String;", "bagCellQuantity", "productName", "getAccessibilityForRemoveItemButton", "(Ljava/lang/String;)Ljava/lang/String;", "numberOfItems", "getAccessibilityBubbleBag", "", "isPriceChecker", "loadingProductDetails", "(Z)Ljava/lang/String;", "titleScanner", "typeBarcodeManually", "titleManualEnterCode", "textManualEnterCode", "placeholderManualEnterCode", "barcodeLengthManualEnterCode", "scanBarcodeManualEnterCode", "submitCTAManualEnterCode", "getProductToastCta", "getProductToastMMCIcon", "getProductToastMMCDescription", "getProductToastDisclaimerText", "env", "priceCheckerDialogCameraSettingsMessage", "checkoutConfirmationPaymentItemCount", "typePayment", "checkoutErrorPayment", "confirmationPaymentItemCount", "endingNumber", "confirmationPaymentCardFormat", "", OrderConfirmationFragment.PURCHASE_DATE, "Lcom/disney/wdpro/commons/x;", "time", "confirmationPaymentPlacedOn", "(JLcom/disney/wdpro/commons/x;)Ljava/lang/String;", "step", "tutorialStepText", "", "tutorialMessages", "()Ljava/util/List;", "tutorialAnalyticsStep", "nextButtonText", "tutorialAnalyticsLinkType", "tutorialAnalyticsPageDetailName", "resId", "tutorialAssetId", "copy", "tutorialDismissDescription", "tutorialLottieAnimationDescription", "totalSteps", "tutorialStepDescription", "(II)Ljava/lang/String;", "tutorialMessagesAccessibility", "getTutorialPrimaryCta", "getTutorialPrimaryCtaAccessibility", "getTutorialStepMessage", "getTutorialDismissButtonText", "getTutorialCloseButtonText", "()Ljava/lang/String;", "storeName", "checkoutTooFarLocationSubHeader", "locationValidatorLocationServicesNotInRangeDetail", "type", "getStoreListUpLiftStoreCardOperatingHourLabel", "label", "start", "end", "storeListUpLiftStoreCardOperatingHourLine", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getTitleSectionStoresNearMe", "titleSectionStoresNearMe", "getStoreListScreenHeader", "storeListScreenHeader", "getStoreListPurchaseHistoryCta", "storeListPurchaseHistoryCta", "getBagDialogConfirmationRemoveItemDismissIcon", "bagDialogConfirmationRemoveItemDismissIcon", "getBagDialogConfirmationRemoveItemTitle", "bagDialogConfirmationRemoveItemTitle", "getBagDialogConfirmationRemoveItemCancel", "bagDialogConfirmationRemoveItemCancel", "getBagDialogConfirmationRemoveItemRemove", "bagDialogConfirmationRemoveItemRemove", "getBagCellDeleteCTA", "bagCellDeleteCTA", "getBagCellSwipeToDeleteCTA", "bagCellSwipeToDeleteCTA", "getBagCheckout", "bagCheckout", "getBagDiscountsWillBeShownAtCheckout", "bagDiscountsWillBeShownAtCheckout", "getBagEmptyTitle", "bagEmptyTitle", "getBagEmptyDescription", "bagEmptyDescription", "getBagEmptyViewTutorial", "bagEmptyViewTutorial", "getBagEmptyScanCTA", "bagEmptyScanCTA", "getBagFeesDisclaimer", "bagFeesDisclaimer", "getBagLeaveDialogTitle", "bagLeaveDialogTitle", "getBagLeaveDialogMessage", "bagLeaveDialogMessage", "getBagLeaveDialogConfirmCTA", "bagLeaveDialogConfirmCTA", "getBagLeaveDialogDenyCTA", "bagLeaveDialogDenyCTA", "getBagLoadersAddItem", "bagLoadersAddItem", "getBagLoadersCalculate", "bagLoadersCalculate", "getBagNavBarTitle", "bagNavBarTitle", "getBagRestoreDialogTitle", "bagRestoreDialogTitle", "getBagRestoreDialogMessage", "bagRestoreDialogMessage", "getBagRestoreDialogConfirmCTA", "bagRestoreDialogConfirmCTA", "getBagRestoreDialogDenyCTA", "bagRestoreDialogDenyCTA", "getBagScanCTA", "bagScanCTA", "getBagSubtotal", "bagSubtotal", "getBagWhereIsMyDiscount", "bagWhereIsMyDiscount", "getBagErrorsTitle", "bagErrorsTitle", "getBagErrorsMessage", "bagErrorsMessage", "getBagErrorsLocationNotAvailable", "bagErrorsLocationNotAvailable", "getBagErrorsFindAnotherStoreCta", "bagErrorsFindAnotherStoreCta", "getBagErrorsPrivacyErrorTitle", "bagErrorsPrivacyErrorTitle", "getBagErrorsPrivacyErrorMessage", "bagErrorsPrivacyErrorMessage", "getBagErrorsLocationPermissionDenied", "bagErrorsLocationPermissionDenied", "getDialogConfirmationRemoveAccessibilityDismissButton", "dialogConfirmationRemoveAccessibilityDismissButton", "getBubbleBagIcon", "bubbleBagIcon", "getAccessibilityBubbleBagIconRole", "accessibilityBubbleBagIconRole", "getAddingToBag", "addingToBag", "getMaxQuantityError", "maxQuantityError", "getAlcoholTobaccoError", "alcoholTobaccoError", "getAddItemErrorsTitle", "addItemErrorsTitle", "getAddItemBarcodeNotFound", "addItemBarcodeNotFound", "getAddItemConnectivityError", "addItemConnectivityError", "getFlashLightTitleError", "flashLightTitleError", "getFlashLightDetailError", "flashLightDetailError", "getScannerCameraTitleError", "scannerCameraTitleError", "getScannerCameraDetailError", "scannerCameraDetailError", "getManualEntryInvalidBarcodeText", "manualEntryInvalidBarcodeText", "getToastAddItemCtaItemAdded", "toastAddItemCtaItemAdded", "getToastAddItemIconItemAdded", "toastAddItemIconItemAdded", "getPriceCheckerFeatureDisabledScreenHeader", "priceCheckerFeatureDisabledScreenHeader", "getPriceCheckerFeatureDisabledScreenTitle", "priceCheckerFeatureDisabledScreenTitle", "getPriceCheckerFeatureDisabledScreenCopy", "priceCheckerFeatureDisabledScreenCopy", "getPriceCheckerFeatureDisabledScreenCta", "priceCheckerFeatureDisabledScreenCta", "getPriceCheckerDialogCameraSettingsTitle", "priceCheckerDialogCameraSettingsTitle", "getPriceCheckerDialogCameraSettingsDismissCTA", "priceCheckerDialogCameraSettingsDismissCTA", "getPriceCheckerDialogCameraSettingsSettingsCTA", "priceCheckerDialogCameraSettingsSettingsCTA", "getPriceCheckerErrorGettingSettings", "priceCheckerErrorGettingSettings", "getPriceCheckerErrorGettingPriceTitle", "priceCheckerErrorGettingPriceTitle", "getPriceCheckerErrorGettingPriceMessage", "priceCheckerErrorGettingPriceMessage", "getPriceCheckerErrorConnectivity", "priceCheckerErrorConnectivity", "getPriceCheckerDialogMMCCloseIcon", "priceCheckerDialogMMCCloseIcon", "getPriceCheckerDialogMMCCTAItemAdded", "priceCheckerDialogMMCCTAItemAdded", "getCheckoutVisaNoSelectedDiscountRemainder", "checkoutVisaNoSelectedDiscountRemainder", "getCheckoutVisaUnSelectedDiscountRemovalReminder", "checkoutVisaUnSelectedDiscountRemovalReminder", "getCheckoutGetTermsAndConditions", "checkoutGetTermsAndConditions", "getCheckoutGetTermsAndConditionsTitleTermsOfUse", "checkoutGetTermsAndConditionsTitleTermsOfUse", "getCheckoutDiscountTitle", "checkoutDiscountTitle", "getCheckoutFeesSectionTitle", "checkoutFeesSectionTitle", "getCheckoutPurchaseButton", "checkoutPurchaseButton", "getCheckoutPaymentHeaderTitle", "checkoutPaymentHeaderTitle", "getCheckoutOfficialCardTitle", "checkoutOfficialCardTitle", "getCheckoutTitleScreen", "checkoutTitleScreen", "getCheckoutItemOriginalPrice", "checkoutItemOriginalPrice", "getCheckoutItemTotalDiscount", "checkoutItemTotalDiscount", "getCheckoutItemTotalTitle", "checkoutItemTotalTitle", "getCheckoutItemTaxes", "checkoutItemTaxes", "getCheckoutItemSubTotal", "checkoutItemSubTotal", "getCheckoutItemPrices", "checkoutItemPrices", "getCheckoutPaymentErrorCreditCard", "checkoutPaymentErrorCreditCard", "getCheckoutPaymentErrorDebitCard", "checkoutPaymentErrorDebitCard", "getCheckoutPaymentErrorDisneyGiftCard", "checkoutPaymentErrorDisneyGiftCard", "getCheckoutPaymentErrorDisneyRewardRedemptionCard", "checkoutPaymentErrorDisneyRewardRedemptionCard", "getCheckoutPaymentErrorDisneyVisaCard", "checkoutPaymentErrorDisneyVisaCard", "getCheckoutPaymentTitle", "checkoutPaymentTitle", "getCheckoutErrorOrderError", "checkoutErrorOrderError", "getCheckoutErrorTitle", "checkoutErrorTitle", "getCheckoutErrorDescription", "checkoutErrorDescription", "getCheckoutErrorMessage", "checkoutErrorMessage", "getCheckoutErrorSecondaryButton", "checkoutErrorSecondaryButton", "getCheckoutRetryButton", "checkoutRetryButton", "getCheckoutErrorSessionExpired", "checkoutErrorSessionExpired", "getCheckoutErrorTryAgain", "checkoutErrorTryAgain", "getConfirmationHeaderDisclaimer", "confirmationHeaderDisclaimer", "getConfirmationImDoneButton", "confirmationImDoneButton", "getConfirmationHeaderTitle", "confirmationHeaderTitle", "getConfirmationExistingPurchaseHeaderTitle", "confirmationExistingPurchaseHeaderTitle", "getConfirmationHeaderThankYou", "confirmationHeaderThankYou", "getConfirmationHeaderShowCode", "confirmationHeaderShowCode", "getConfirmationCurrentTimeDescription", "confirmationCurrentTimeDescription", "getConfirmationPurchasedDescription", "confirmationPurchasedDescription", "getConfirmationOrderIdDescription", "confirmationOrderIdDescription", "getConfirmationTotalItemsDescription", "confirmationTotalItemsDescription", "getConfirmationTotalPriceDescription", "confirmationTotalPriceDescription", "getConfirmationPaymentTitle", "confirmationPaymentTitle", "getConfirmationPaymentOriginalPrice", "confirmationPaymentOriginalPrice", "getConfirmationPaymentTotalDiscount", "confirmationPaymentTotalDiscount", "getConfirmationPaymentSubTotal", "confirmationPaymentSubTotal", "getConfirmationPaymentTax", "confirmationPaymentTax", "getConfirmationPaymentTotalPaymentDue", "confirmationPaymentTotalPaymentDue", "getConfirmationPaymentPrices", "confirmationPaymentPrices", "getConfirmationPaymentGift", "confirmationPaymentGift", "getConfirmationPaymentReward", "confirmationPaymentReward", "getConfirmationErrorBannerTitle", "confirmationErrorBannerTitle", "getConfirmationErrorBannerMessage", "confirmationErrorBannerMessage", "getCheckoutPreciseLocationTitle", "checkoutPreciseLocationTitle", "getCheckoutPreciseLocationHeader", "checkoutPreciseLocationHeader", "getCheckoutPreciseLocationSubHeader", "checkoutPreciseLocationSubHeader", "getCheckoutPreciseLocationButton", "checkoutPreciseLocationButton", "getCheckoutTooFarLocationHeader", "checkoutTooFarLocationHeader", "getCheckoutTooFarLocationButton", "checkoutTooFarLocationButton", "getCheckoutLocationServicesRequiredTitle", "checkoutLocationServicesRequiredTitle", "getCheckoutLocationServicesRequiredHeader", "checkoutLocationServicesRequiredHeader", "getCheckoutLocationServicesRequiredSubHeader", "checkoutLocationServicesRequiredSubHeader", "getCheckoutLocationServicesRequiredButton", "checkoutLocationServicesRequiredButton", "getPurchaseHistoryHeader", "purchaseHistoryHeader", "getPurchaseHistoryEmptyTitle", "purchaseHistoryEmptyTitle", "getPurchaseHistoryEmptyMessage", "purchaseHistoryEmptyMessage", "getPurchaseHistoryFooterMessage", "purchaseHistoryFooterMessage", "getPurchaseHistoryViewDetailsCta", "purchaseHistoryViewDetailsCta", "getLocationValidatorLocationServiceOffNavTitle", "locationValidatorLocationServiceOffNavTitle", "getLocationValidatorLocationServiceOffTitle", "locationValidatorLocationServiceOffTitle", "getLocationValidatorLocationServiceOffDetail", "locationValidatorLocationServiceOffDetail", "getLocationValidatorLocationServiceOffCta", "locationValidatorLocationServiceOffCta", "getLocationValidatorLocationServiceOffSettingsCta", "locationValidatorLocationServiceOffSettingsCta", "getLocationValidatorLocationServiceOffCancelCta", "locationValidatorLocationServiceOffCancelCta", "getLocationValidatorPreciseLocationOffNavTitle", "locationValidatorPreciseLocationOffNavTitle", "getLocationValidatorPreciseLocationOffTitle", "locationValidatorPreciseLocationOffTitle", "getLocationValidatorPreciseLocationOffDetail", "locationValidatorPreciseLocationOffDetail", "getLocationValidatorPreciseLocationOffCta", "locationValidatorPreciseLocationOffCta", "getLocationValidatorLocationServicesNotInRangeTitle", "locationValidatorLocationServicesNotInRangeTitle", "getLocationValidatorLocationServicesNotInRangeDefaultStore", "locationValidatorLocationServicesNotInRangeDefaultStore", "getLocationValidatorLocationServicesNotInRangeCta", "locationValidatorLocationServicesNotInRangeCta", "getStoreListUpLiftTitle", "storeListUpLiftTitle", "getStoreListUpLiftStoreCardStartScanningCTA", "storeListUpLiftStoreCardStartScanningCTA", "getStoreListUpLiftParticipantStoresTitle", "storeListUpLiftParticipantStoresTitle", "getStoreListUpLiftOtherParticipantStoresTitle", "storeListUpLiftOtherParticipantStoresTitle", "getStoreListUpLiftParticipantStoresDescription", "storeListUpLiftParticipantStoresDescription", "getStoreListUpLiftNeedHelpPurchaseHistoryLabel", "storeListUpLiftNeedHelpPurchaseHistoryLabel", "getStoreListUpLiftNeedHelpPurchaseHistoryIcon", "storeListUpLiftNeedHelpPurchaseHistoryIcon", "getStoreListUpLiftNeedHelpTutorialLabel", "storeListUpLiftNeedHelpTutorialLabel", "getStoreListUpLiftNeedHelpTutorialIcon", "storeListUpLiftNeedHelpTutorialIcon", "getStoreListUpLiftNeedHelpLearnMoreLabel", "storeListUpLiftNeedHelpLearnMoreLabel", "getStoreListUpLiftNeedHelpLearnMoreIcon", "storeListUpLiftNeedHelpLearnMoreIcon", "getStoreListUpLiftNeedHelpTitle", "storeListUpLiftNeedHelpTitle", "getStoreListUpLiftErrorTitle", "storeListUpLiftErrorTitle", "getStoreListUpLiftErrorMessage", "storeListUpLiftErrorMessage", "getStoreListUpLiftErrorCta", "storeListUpLiftErrorCta", "getStoreListUpLiftCloseIcon", "storeListUpLiftCloseIcon", "getStoreListUpLiftYouAreHereLabel", "storeListUpLiftYouAreHereLabel", "getStoreListUpLiftExpandLocationsTitle", "storeListUpLiftExpandLocationsTitle", "getStoreListUpLiftExpandLocationsIcon", "storeListUpLiftExpandLocationsIcon", "getStoreListUpLiftCollapseLocationsTitle", "storeListUpLiftCollapseLocationsTitle", "getStoreListUpLiftCollapseLocationsIcon", "storeListUpLiftCollapseLocationsIcon", "getStoreListUpLiftSavedItemsDialogTitle", "storeListUpLiftSavedItemsDialogTitle", "getStoreListUpLiftSavedItemsDialogMessage", "storeListUpLiftSavedItemsDialogMessage", "getStoreListUpLiftSavedItemsDialogNoCTA", "storeListUpLiftSavedItemsDialogNoCTA", "getStoreListUpLiftSavedItemsDialogYesCTA", "storeListUpLiftSavedItemsDialogYesCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ScanAndGoCopyProvider {
    @NotNull
    String bagCellQuantity(int quantity);

    @NotNull
    String bagMaxQuantityReachedMessage(int quantity);

    @NotNull
    String barcodeLengthManualEnterCode(boolean isPriceChecker);

    @NotNull
    String checkoutConfirmationPaymentItemCount(int numberOfItems);

    @NotNull
    String checkoutErrorPayment(@NotNull String typePayment);

    @NotNull
    String checkoutTooFarLocationSubHeader(@Nullable String storeName);

    @NotNull
    String confirmationPaymentCardFormat(@NotNull String endingNumber);

    @NotNull
    String confirmationPaymentItemCount(int numberOfItems);

    @NotNull
    String confirmationPaymentPlacedOn(long purchaseDate, @NotNull x time);

    @NotNull
    String getAccessibilityBubbleBag(int numberOfItems);

    @NotNull
    String getAccessibilityBubbleBagIconRole();

    @NotNull
    String getAccessibilityForRemoveItemButton(@NotNull String productName);

    @NotNull
    String getAddItemBarcodeNotFound();

    @NotNull
    String getAddItemConnectivityError();

    @NotNull
    String getAddItemErrorsTitle();

    @NotNull
    String getAddingToBag();

    @NotNull
    String getAlcoholTobaccoError();

    @NotNull
    String getBagCellDeleteCTA();

    @NotNull
    String getBagCellSwipeToDeleteCTA();

    @NotNull
    String getBagCheckout();

    @NotNull
    String getBagDialogConfirmationRemoveItemCancel();

    @NotNull
    String getBagDialogConfirmationRemoveItemDismissIcon();

    @NotNull
    String getBagDialogConfirmationRemoveItemRemove();

    @NotNull
    String getBagDialogConfirmationRemoveItemTitle();

    @NotNull
    String getBagDiscountsWillBeShownAtCheckout();

    @NotNull
    String getBagEmptyDescription();

    @NotNull
    String getBagEmptyScanCTA();

    @NotNull
    String getBagEmptyTitle();

    @NotNull
    String getBagEmptyViewTutorial();

    @NotNull
    String getBagErrorsFindAnotherStoreCta();

    @NotNull
    String getBagErrorsLocationNotAvailable();

    @NotNull
    String getBagErrorsLocationPermissionDenied();

    @NotNull
    String getBagErrorsMessage();

    @NotNull
    String getBagErrorsPrivacyErrorMessage();

    @NotNull
    String getBagErrorsPrivacyErrorTitle();

    @NotNull
    String getBagErrorsTitle();

    @Nullable
    String getBagFeesDisclaimer();

    @NotNull
    String getBagLeaveDialogConfirmCTA();

    @NotNull
    String getBagLeaveDialogDenyCTA();

    @NotNull
    String getBagLeaveDialogMessage();

    @NotNull
    String getBagLeaveDialogTitle();

    @NotNull
    String getBagLoadersAddItem();

    @NotNull
    String getBagLoadersCalculate();

    @NotNull
    String getBagNavBarTitle();

    @NotNull
    String getBagRestoreDialogConfirmCTA();

    @NotNull
    String getBagRestoreDialogDenyCTA();

    @NotNull
    String getBagRestoreDialogMessage();

    @NotNull
    String getBagRestoreDialogTitle();

    @NotNull
    String getBagScanCTA();

    @NotNull
    String getBagSubtotal();

    @NotNull
    String getBagWhereIsMyDiscount();

    @NotNull
    String getBubbleBagIcon();

    @NotNull
    String getCheckoutDiscountTitle();

    @NotNull
    String getCheckoutErrorDescription();

    @NotNull
    String getCheckoutErrorMessage();

    @NotNull
    String getCheckoutErrorOrderError();

    @NotNull
    String getCheckoutErrorSecondaryButton();

    @NotNull
    String getCheckoutErrorSessionExpired();

    @NotNull
    String getCheckoutErrorTitle();

    @NotNull
    String getCheckoutErrorTryAgain();

    @NotNull
    String getCheckoutFeesSectionTitle();

    @NotNull
    String getCheckoutGetTermsAndConditions();

    @NotNull
    String getCheckoutGetTermsAndConditionsTitleTermsOfUse();

    @NotNull
    String getCheckoutItemOriginalPrice();

    @NotNull
    String getCheckoutItemPrices();

    @NotNull
    String getCheckoutItemSubTotal();

    @NotNull
    String getCheckoutItemTaxes();

    @NotNull
    String getCheckoutItemTotalDiscount();

    @NotNull
    String getCheckoutItemTotalTitle();

    @NotNull
    String getCheckoutLocationServicesRequiredButton();

    @NotNull
    String getCheckoutLocationServicesRequiredHeader();

    @NotNull
    String getCheckoutLocationServicesRequiredSubHeader();

    @NotNull
    String getCheckoutLocationServicesRequiredTitle();

    @NotNull
    String getCheckoutOfficialCardTitle();

    @NotNull
    String getCheckoutPaymentErrorCreditCard();

    @NotNull
    String getCheckoutPaymentErrorDebitCard();

    @NotNull
    String getCheckoutPaymentErrorDisneyGiftCard();

    @NotNull
    String getCheckoutPaymentErrorDisneyRewardRedemptionCard();

    @NotNull
    String getCheckoutPaymentErrorDisneyVisaCard();

    @NotNull
    String getCheckoutPaymentHeaderTitle();

    @NotNull
    String getCheckoutPaymentTitle();

    @NotNull
    String getCheckoutPreciseLocationButton();

    @NotNull
    String getCheckoutPreciseLocationHeader();

    @NotNull
    String getCheckoutPreciseLocationSubHeader();

    @NotNull
    String getCheckoutPreciseLocationTitle();

    @NotNull
    String getCheckoutPurchaseButton();

    @NotNull
    String getCheckoutRetryButton();

    @NotNull
    String getCheckoutTitleScreen();

    @NotNull
    String getCheckoutTooFarLocationButton();

    @NotNull
    String getCheckoutTooFarLocationHeader();

    @NotNull
    String getCheckoutVisaNoSelectedDiscountRemainder();

    @NotNull
    String getCheckoutVisaUnSelectedDiscountRemovalReminder();

    @NotNull
    String getConfirmationCurrentTimeDescription();

    @NotNull
    String getConfirmationErrorBannerMessage();

    @NotNull
    String getConfirmationErrorBannerTitle();

    @NotNull
    String getConfirmationExistingPurchaseHeaderTitle();

    @NotNull
    String getConfirmationHeaderDisclaimer();

    @NotNull
    String getConfirmationHeaderShowCode();

    @NotNull
    String getConfirmationHeaderThankYou();

    @NotNull
    String getConfirmationHeaderTitle();

    @NotNull
    String getConfirmationImDoneButton();

    @NotNull
    String getConfirmationOrderIdDescription();

    @NotNull
    String getConfirmationPaymentGift();

    @NotNull
    String getConfirmationPaymentOriginalPrice();

    @NotNull
    String getConfirmationPaymentPrices();

    @NotNull
    String getConfirmationPaymentReward();

    @NotNull
    String getConfirmationPaymentSubTotal();

    @NotNull
    String getConfirmationPaymentTax();

    @NotNull
    String getConfirmationPaymentTitle();

    @NotNull
    String getConfirmationPaymentTotalDiscount();

    @NotNull
    String getConfirmationPaymentTotalPaymentDue();

    @NotNull
    String getConfirmationPurchasedDescription();

    @NotNull
    String getConfirmationTotalItemsDescription();

    @NotNull
    String getConfirmationTotalPriceDescription();

    @NotNull
    String getDialogConfirmationRemoveAccessibilityDismissButton();

    @NotNull
    String getFlashLightDetailError();

    @NotNull
    String getFlashLightTitleError();

    @NotNull
    String getLocationValidatorLocationServiceOffCancelCta();

    @NotNull
    String getLocationValidatorLocationServiceOffCta();

    @NotNull
    String getLocationValidatorLocationServiceOffDetail();

    @NotNull
    String getLocationValidatorLocationServiceOffNavTitle();

    @NotNull
    String getLocationValidatorLocationServiceOffSettingsCta();

    @NotNull
    String getLocationValidatorLocationServiceOffTitle();

    @NotNull
    String getLocationValidatorLocationServicesNotInRangeCta();

    @NotNull
    String getLocationValidatorLocationServicesNotInRangeDefaultStore();

    @NotNull
    String getLocationValidatorLocationServicesNotInRangeTitle();

    @NotNull
    String getLocationValidatorPreciseLocationOffCta();

    @NotNull
    String getLocationValidatorPreciseLocationOffDetail();

    @NotNull
    String getLocationValidatorPreciseLocationOffNavTitle();

    @NotNull
    String getLocationValidatorPreciseLocationOffTitle();

    @NotNull
    String getManualEntryInvalidBarcodeText();

    @NotNull
    String getMaxQuantityError();

    @NotNull
    String getPriceCheckerDialogCameraSettingsDismissCTA();

    @NotNull
    String getPriceCheckerDialogCameraSettingsSettingsCTA();

    @NotNull
    String getPriceCheckerDialogCameraSettingsTitle();

    @NotNull
    String getPriceCheckerDialogMMCCTAItemAdded();

    @NotNull
    String getPriceCheckerDialogMMCCloseIcon();

    @NotNull
    String getPriceCheckerErrorConnectivity();

    @NotNull
    String getPriceCheckerErrorGettingPriceMessage();

    @NotNull
    String getPriceCheckerErrorGettingPriceTitle();

    @NotNull
    String getPriceCheckerErrorGettingSettings();

    @NotNull
    String getPriceCheckerFeatureDisabledScreenCopy();

    @NotNull
    String getPriceCheckerFeatureDisabledScreenCta();

    @NotNull
    String getPriceCheckerFeatureDisabledScreenHeader();

    @NotNull
    String getPriceCheckerFeatureDisabledScreenTitle();

    @NotNull
    String getProductToastCta(boolean isPriceChecker);

    @Nullable
    String getProductToastDisclaimerText(boolean isPriceChecker);

    @Nullable
    String getProductToastMMCDescription(boolean isPriceChecker);

    @Nullable
    String getProductToastMMCIcon(boolean isPriceChecker);

    @NotNull
    String getPurchaseHistoryEmptyMessage();

    @NotNull
    String getPurchaseHistoryEmptyTitle();

    @Nullable
    String getPurchaseHistoryFooterMessage();

    @NotNull
    String getPurchaseHistoryHeader();

    @NotNull
    String getPurchaseHistoryViewDetailsCta();

    @NotNull
    String getScannerCameraDetailError();

    @NotNull
    String getScannerCameraTitleError();

    @NotNull
    String getStoreListPurchaseHistoryCta();

    @NotNull
    String getStoreListScreenHeader();

    @NotNull
    String getStoreListUpLiftCloseIcon();

    @NotNull
    String getStoreListUpLiftCollapseLocationsIcon();

    @NotNull
    String getStoreListUpLiftCollapseLocationsTitle();

    @NotNull
    String getStoreListUpLiftErrorCta();

    @NotNull
    String getStoreListUpLiftErrorMessage();

    @NotNull
    String getStoreListUpLiftErrorTitle();

    @NotNull
    String getStoreListUpLiftExpandLocationsIcon();

    @NotNull
    String getStoreListUpLiftExpandLocationsTitle();

    @NotNull
    String getStoreListUpLiftNeedHelpLearnMoreIcon();

    @NotNull
    String getStoreListUpLiftNeedHelpLearnMoreLabel();

    @NotNull
    String getStoreListUpLiftNeedHelpPurchaseHistoryIcon();

    @NotNull
    String getStoreListUpLiftNeedHelpPurchaseHistoryLabel();

    @NotNull
    String getStoreListUpLiftNeedHelpTitle();

    @NotNull
    String getStoreListUpLiftNeedHelpTutorialIcon();

    @NotNull
    String getStoreListUpLiftNeedHelpTutorialLabel();

    @NotNull
    String getStoreListUpLiftOtherParticipantStoresTitle();

    @NotNull
    String getStoreListUpLiftParticipantStoresDescription();

    @NotNull
    String getStoreListUpLiftParticipantStoresTitle();

    @NotNull
    String getStoreListUpLiftSavedItemsDialogMessage();

    @NotNull
    String getStoreListUpLiftSavedItemsDialogNoCTA();

    @NotNull
    String getStoreListUpLiftSavedItemsDialogTitle();

    @NotNull
    String getStoreListUpLiftSavedItemsDialogYesCTA();

    @NotNull
    String getStoreListUpLiftStoreCardOperatingHourLabel(@NotNull String type);

    @NotNull
    String getStoreListUpLiftStoreCardStartScanningCTA();

    @NotNull
    String getStoreListUpLiftTitle();

    @NotNull
    String getStoreListUpLiftYouAreHereLabel();

    @NotNull
    String getTitleSectionStoresNearMe();

    @NotNull
    String getToastAddItemCtaItemAdded();

    @NotNull
    String getToastAddItemIconItemAdded();

    @NotNull
    String getTutorialCloseButtonText();

    @NotNull
    String getTutorialDismissButtonText(int step);

    @NotNull
    String getTutorialPrimaryCta(int step, int totalSteps);

    @NotNull
    String getTutorialPrimaryCtaAccessibility(int step, int totalSteps);

    @Nullable
    String getTutorialStepMessage(int step);

    @NotNull
    String loadingProductDetails(boolean isPriceChecker);

    @NotNull
    String locationValidatorLocationServicesNotInRangeDetail(@NotNull String storeName);

    @NotNull
    String placeholderManualEnterCode(boolean isPriceChecker);

    @NotNull
    String priceCheckerDialogCameraSettingsMessage(@NotNull String env);

    @NotNull
    String scanBarcodeManualEnterCode(boolean isPriceChecker);

    @Nullable
    String storeListUpLiftStoreCardOperatingHourLine(@Nullable String label, @Nullable String start, @Nullable String end);

    @NotNull
    String submitCTAManualEnterCode(boolean isPriceChecker);

    @NotNull
    String textManualEnterCode(boolean isPriceChecker);

    @NotNull
    String titleManualEnterCode(boolean isPriceChecker);

    @NotNull
    String titleScanner(boolean isPriceChecker);

    @NotNull
    String tutorialAnalyticsLinkType(@NotNull String nextButtonText);

    @NotNull
    String tutorialAnalyticsPageDetailName(@NotNull String step);

    @NotNull
    String tutorialAnalyticsStep(int step);

    @NotNull
    String tutorialAssetId(int resId);

    @NotNull
    String tutorialDismissDescription(@NotNull String copy);

    @NotNull
    String tutorialLottieAnimationDescription(int step);

    @NotNull
    List<String> tutorialMessages();

    @NotNull
    List<String> tutorialMessagesAccessibility();

    @NotNull
    String tutorialStepDescription(int step, int totalSteps);

    @NotNull
    String tutorialStepText(int step);

    @NotNull
    String typeBarcodeManually(boolean isPriceChecker);
}

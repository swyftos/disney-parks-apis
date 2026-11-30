package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0003\bÉ\u0001\b\u0007\u0018\u00002\u00020\u0001B»\u0006\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003\u0012\u0006\u00109\u001a\u00020\u0003\u0012\u0006\u0010:\u001a\u00020\u0003\u0012\u0006\u0010;\u001a\u00020\u0003\u0012\u0006\u0010<\u001a\u00020\u0003\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010?\u001a\u00020\u0003\u0012\u0006\u0010@\u001a\u00020\u0003\u0012\u0006\u0010A\u001a\u00020\u0003\u0012\u0006\u0010B\u001a\u00020\u0003\u0012\u0006\u0010C\u001a\u00020\u0003\u0012\u0006\u0010D\u001a\u00020\u0003\u0012\u0006\u0010E\u001a\u00020\u0003\u0012\u0006\u0010F\u001a\u00020\u0003\u0012\u0006\u0010G\u001a\u00020\u0003\u0012\u0006\u0010H\u001a\u00020\u0003\u0012\u0006\u0010I\u001a\u00020\u0003\u0012\u0006\u0010J\u001a\u00020\u0003\u0012\u0006\u0010K\u001a\u00020\u0003\u0012\u0006\u0010L\u001a\u00020\u0003\u0012\u0006\u0010M\u001a\u00020\u0003\u0012\u0006\u0010N\u001a\u00020\u0003\u0012\u0006\u0010O\u001a\u00020\u0003\u0012\u0006\u0010P\u001a\u00020\u0003\u0012\u0006\u0010Q\u001a\u00020\u0003\u0012\u0006\u0010R\u001a\u00020\u0003\u0012\u0006\u0010S\u001a\u00020\u0003\u0012\u0006\u0010T\u001a\u00020\u0003\u0012\u0006\u0010U\u001a\u00020\u0003\u0012\u0006\u0010V\u001a\u00020\u0003\u0012\u0006\u0010W\u001a\u00020\u0003\u0012\b\u0010X\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010Y\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010Z\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010[\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\\\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010]\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010^\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010_\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010`\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bf\u0010gR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010iR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010iR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010iR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010iR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010iR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010iR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010iR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010iR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010iR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010iR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010iR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010iR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010iR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010iR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010iR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010iR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010iR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010iR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010iR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b}\u0010iR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010iR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010iR\u0012\u0010\u001a\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010iR\u0012\u0010\u001b\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010iR\u0012\u0010\u001c\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010iR\u0012\u0010\u001d\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010iR\u0012\u0010\u001e\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010iR\u0012\u0010\u001f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010iR\u0012\u0010 \u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010iR\u0012\u0010!\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010iR\u0012\u0010\"\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010iR\u0012\u0010#\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010iR\u0012\u0010$\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010iR\u0012\u0010%\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010iR\u0012\u0010&\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010iR\u0012\u0010'\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010iR\u0012\u0010(\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010iR\u0012\u0010)\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010iR\u0012\u0010*\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010iR\u0012\u0010+\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010iR\u0012\u0010,\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010iR\u0012\u0010-\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010iR\u0012\u0010.\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010iR\u0012\u0010/\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010iR\u0012\u00100\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010iR\u0012\u00101\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010iR\u0012\u00102\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010iR\u0012\u00103\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010iR\u0012\u00104\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010iR\u0012\u00105\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010iR\u0012\u00106\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010iR\u0012\u00107\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010iR\u0012\u00108\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010iR\u0012\u00109\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010iR\u0012\u0010:\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b \u0001\u0010iR\u0012\u0010;\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¡\u0001\u0010iR\u0012\u0010<\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¢\u0001\u0010iR\u0012\u0010=\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b£\u0001\u0010iR\u0012\u0010>\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¤\u0001\u0010iR\u0012\u0010?\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¥\u0001\u0010iR\u0012\u0010@\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¦\u0001\u0010iR\u0012\u0010A\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b§\u0001\u0010iR\u0012\u0010B\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¨\u0001\u0010iR\u0012\u0010C\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b©\u0001\u0010iR\u0012\u0010D\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bª\u0001\u0010iR\u0012\u0010E\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b«\u0001\u0010iR\u0012\u0010F\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¬\u0001\u0010iR\u0012\u0010G\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010iR\u0012\u0010H\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b®\u0001\u0010iR\u0012\u0010I\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¯\u0001\u0010iR\u0012\u0010J\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b°\u0001\u0010iR\u0012\u0010K\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b±\u0001\u0010iR\u0012\u0010L\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b²\u0001\u0010iR\u0012\u0010M\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b³\u0001\u0010iR\u0012\u0010N\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010iR\u0012\u0010O\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bµ\u0001\u0010iR\u0012\u0010P\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¶\u0001\u0010iR\u0012\u0010Q\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b·\u0001\u0010iR\u0012\u0010R\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¸\u0001\u0010iR\u0012\u0010S\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¹\u0001\u0010iR\u0012\u0010T\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bº\u0001\u0010iR\u0012\u0010U\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b»\u0001\u0010iR\u0012\u0010V\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¼\u0001\u0010iR\u0012\u0010W\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b½\u0001\u0010iR\u0014\u0010X\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b¾\u0001\u0010iR\u0014\u0010Y\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b¿\u0001\u0010iR\u0014\u0010Z\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÀ\u0001\u0010iR\u0014\u0010[\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÁ\u0001\u0010iR\u0014\u0010\\\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÂ\u0001\u0010iR\u0014\u0010]\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÃ\u0001\u0010iR\u0014\u0010^\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÄ\u0001\u0010iR\u0014\u0010_\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÅ\u0001\u0010iR\u0014\u0010`\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÆ\u0001\u0010iR\u0014\u0010a\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÇ\u0001\u0010iR\u0014\u0010b\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÈ\u0001\u0010iR\u0014\u0010c\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÉ\u0001\u0010iR\u0014\u0010d\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bÊ\u0001\u0010iR\u0014\u0010e\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bË\u0001\u0010i¨\u0006Ì\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/DynamicContent;", "Ljava/io/Serializable;", "questionnaireIncreasePartySizeDisclaimerText", "", "defaultGratuityIncludedDisclaimerText", "gratuityIncludedDisclaimerText", "partySizeText", "adultCategoryText", "childCategoryText", "infantCategoryText", "enterPhoneNumberText", "contactInformationDisclaimerText", "nonUSPhoneNumberDisclaimerText", "confirmationTitleText", "confirmationFullText", "confirmationSMSAndPushNotificationEnabledText", "confirmationWithPhoneNumberFullText", "confirmationPushNotificationOnlyEnabledText", "confirmationNoSMSNoPushNotificationEnabledText", "adultCategoryLegendSingular", "adultCategoryLegendPlural", "childCategoryLegendSingular", "childCategoryLegendPlural", "infantCategoryLegendSingular", "infantCategoryLegendPlural", "checkinDisabledText", "checkinDisabledSectionTitle", "checkinDisabledTitle", "locationServicesTurnedOffText", "locationServicesTurnedOffTitle", "locationServicesTurnedOffSectionTitle", "distanceInMetersMessageText", "distanceInMetersMessageTitle", "alreadyCheckedinMessageTitle", "alreadyCheckedinMessageText", "tableIsReadyMessageTitle", "tableIsReadyMessageText", "checkinOutOfWindowText", "checkinWithinWindowText", "checkinWithinWindowOutOfRangeText", "checkinLateWindowText", "unableToModifyCancelReservationText", "guestAlreadyAddedToWaitListText", "waitTimeExceedsMaxTimeText", "joinWalkUpListTitle", "joinWalkUpListMessage", "joinWalkupListPartySizeDisclaimer", "joinWalkUpListEstimatedWaitTimeText", "joinWalkUpListOnlyOneAllowedText", "joinWalkUpListDefaultPartySizeDisclaimer", "joinWalkUpListExceededWaitTimeMessage", "cancelWalkupTitle", "cancelWalkUpMessage", "conflictingWalkUpTitle", "conflictingWalkUpMessage", "maxCapacityErrorTitle", "maxCapacityErrorMessage", "walkupListLocationsNotAcceptingWalkupsDisclaimer", "walkupListMoveCloserMessage", "walkupListCapacityMessage", "walkupPartyMixAddGuestsDisclaimer", "walkupConfirmationTitle", "walkupConfirmationMessage", "walkupConfirmationWaitTimesChangedMessage", "walkupConfirmationWaitTimeIncreasedDisclaimer", "walkupConfirmationWaitTimeDecreasedDisclaimer", "waitTimesErrorTitle", "waitTimesErrorMessage", "waitTimesErrorDueToPartySizeAndCapacityTitle", "waitTimesErrorDueToPartySizeAndCapacityMessage", "waitTimesErrorDueToLocationClosedTitle", "waitTimesErrorDueToLocationClosedMessage", "waitTimesErrorDueToWalkupDisabledTitle", "waitTimesErrorDueToWalkupDisabledMessage", "qrCodeGuestAlreadyOnListTitle", "qrCodeGuestAlreadyOnListMessage", "walkupReservationTooFarAlertTitle", "walkupReservationTooFarAlertMessage", "walkupListGenericErrorTitle", "walkupListGenericErrorMessage", "increasePartySizeMultipleGuestsDisclaimerText", "increasePartySizeOneGuestDisclaimerText", "increasePartySizeDisclaimerText", "increasePartySizeSingularDisclaimerText", "allergyOptionsShortDisclaimerText", "preciseLocationOffTitle", "preciseLocationOffMessage", "preciseLocationOffCTA", "joinWalkupListAtCapacityTitle", "joinWalkupListAtCapacityMessage", "notificationsModuleTitle", "notificationsModuleNotificationsEnabledReminder", "notificationsModuleNotificationsEnabledIcon", "notificationsModuleSmsReminder", "notificationsModuleSmsIcon", "notificationsModuleSmsDisclaimer", "notificationsModulePrivacyRights", "submitHalfStackMessage", "submitHalfStackConfirmCTA", "submitHalfStackCancelCTA", "contactInlineMessage", "notificationInlineMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getQuestionnaireIncreasePartySizeDisclaimerText", "()Ljava/lang/String;", "getDefaultGratuityIncludedDisclaimerText", "getGratuityIncludedDisclaimerText", "getPartySizeText", "getAdultCategoryText", "getChildCategoryText", "getInfantCategoryText", "getEnterPhoneNumberText", "getContactInformationDisclaimerText", "getNonUSPhoneNumberDisclaimerText", "getConfirmationTitleText", "getConfirmationFullText", "getConfirmationSMSAndPushNotificationEnabledText", "getConfirmationWithPhoneNumberFullText", "getConfirmationPushNotificationOnlyEnabledText", "getConfirmationNoSMSNoPushNotificationEnabledText", "getAdultCategoryLegendSingular", "getAdultCategoryLegendPlural", "getChildCategoryLegendSingular", "getChildCategoryLegendPlural", "getInfantCategoryLegendSingular", "getInfantCategoryLegendPlural", "getCheckinDisabledText", "getCheckinDisabledSectionTitle", "getCheckinDisabledTitle", "getLocationServicesTurnedOffText", "getLocationServicesTurnedOffTitle", "getLocationServicesTurnedOffSectionTitle", "getDistanceInMetersMessageText", "getDistanceInMetersMessageTitle", "getAlreadyCheckedinMessageTitle", "getAlreadyCheckedinMessageText", "getTableIsReadyMessageTitle", "getTableIsReadyMessageText", "getCheckinOutOfWindowText", "getCheckinWithinWindowText", "getCheckinWithinWindowOutOfRangeText", "getCheckinLateWindowText", "getUnableToModifyCancelReservationText", "getGuestAlreadyAddedToWaitListText", "getWaitTimeExceedsMaxTimeText", "getJoinWalkUpListTitle", "getJoinWalkUpListMessage", "getJoinWalkupListPartySizeDisclaimer", "getJoinWalkUpListEstimatedWaitTimeText", "getJoinWalkUpListOnlyOneAllowedText", "getJoinWalkUpListDefaultPartySizeDisclaimer", "getJoinWalkUpListExceededWaitTimeMessage", "getCancelWalkupTitle", "getCancelWalkUpMessage", "getConflictingWalkUpTitle", "getConflictingWalkUpMessage", "getMaxCapacityErrorTitle", "getMaxCapacityErrorMessage", "getWalkupListLocationsNotAcceptingWalkupsDisclaimer", "getWalkupListMoveCloserMessage", "getWalkupListCapacityMessage", "getWalkupPartyMixAddGuestsDisclaimer", "getWalkupConfirmationTitle", "getWalkupConfirmationMessage", "getWalkupConfirmationWaitTimesChangedMessage", "getWalkupConfirmationWaitTimeIncreasedDisclaimer", "getWalkupConfirmationWaitTimeDecreasedDisclaimer", "getWaitTimesErrorTitle", "getWaitTimesErrorMessage", "getWaitTimesErrorDueToPartySizeAndCapacityTitle", "getWaitTimesErrorDueToPartySizeAndCapacityMessage", "getWaitTimesErrorDueToLocationClosedTitle", "getWaitTimesErrorDueToLocationClosedMessage", "getWaitTimesErrorDueToWalkupDisabledTitle", "getWaitTimesErrorDueToWalkupDisabledMessage", "getQrCodeGuestAlreadyOnListTitle", "getQrCodeGuestAlreadyOnListMessage", "getWalkupReservationTooFarAlertTitle", "getWalkupReservationTooFarAlertMessage", "getWalkupListGenericErrorTitle", "getWalkupListGenericErrorMessage", "getIncreasePartySizeMultipleGuestsDisclaimerText", "getIncreasePartySizeOneGuestDisclaimerText", "getIncreasePartySizeDisclaimerText", "getIncreasePartySizeSingularDisclaimerText", "getAllergyOptionsShortDisclaimerText", "getPreciseLocationOffTitle", "getPreciseLocationOffMessage", "getPreciseLocationOffCTA", "getJoinWalkupListAtCapacityTitle", "getJoinWalkupListAtCapacityMessage", "getNotificationsModuleTitle", "getNotificationsModuleNotificationsEnabledReminder", "getNotificationsModuleNotificationsEnabledIcon", "getNotificationsModuleSmsReminder", "getNotificationsModuleSmsIcon", "getNotificationsModuleSmsDisclaimer", "getNotificationsModulePrivacyRights", "getSubmitHalfStackMessage", "getSubmitHalfStackConfirmCTA", "getSubmitHalfStackCancelCTA", "getContactInlineMessage", "getNotificationInlineMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DynamicContent implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String adultCategoryLegendPlural;

    @NotNull
    private final String adultCategoryLegendSingular;

    @NotNull
    private final String adultCategoryText;

    @NotNull
    private final String allergyOptionsShortDisclaimerText;

    @NotNull
    private final String alreadyCheckedinMessageText;

    @NotNull
    private final String alreadyCheckedinMessageTitle;

    @NotNull
    private final String cancelWalkUpMessage;

    @NotNull
    private final String cancelWalkupTitle;

    @NotNull
    private final String checkinDisabledSectionTitle;

    @NotNull
    private final String checkinDisabledText;

    @NotNull
    private final String checkinDisabledTitle;

    @NotNull
    private final String checkinLateWindowText;

    @NotNull
    private final String checkinOutOfWindowText;

    @NotNull
    private final String checkinWithinWindowOutOfRangeText;

    @NotNull
    private final String checkinWithinWindowText;

    @NotNull
    private final String childCategoryLegendPlural;

    @NotNull
    private final String childCategoryLegendSingular;

    @NotNull
    private final String childCategoryText;

    @NotNull
    private final String confirmationFullText;

    @NotNull
    private final String confirmationNoSMSNoPushNotificationEnabledText;

    @NotNull
    private final String confirmationPushNotificationOnlyEnabledText;

    @NotNull
    private final String confirmationSMSAndPushNotificationEnabledText;

    @NotNull
    private final String confirmationTitleText;

    @NotNull
    private final String confirmationWithPhoneNumberFullText;

    @NotNull
    private final String conflictingWalkUpMessage;

    @NotNull
    private final String conflictingWalkUpTitle;

    @NotNull
    private final String contactInformationDisclaimerText;

    @Nullable
    private final String contactInlineMessage;

    @NotNull
    private final String defaultGratuityIncludedDisclaimerText;

    @NotNull
    private final String distanceInMetersMessageText;

    @NotNull
    private final String distanceInMetersMessageTitle;

    @NotNull
    private final String enterPhoneNumberText;

    @NotNull
    private final String gratuityIncludedDisclaimerText;

    @NotNull
    private final String guestAlreadyAddedToWaitListText;

    @NotNull
    private final String increasePartySizeDisclaimerText;

    @NotNull
    private final String increasePartySizeMultipleGuestsDisclaimerText;

    @NotNull
    private final String increasePartySizeOneGuestDisclaimerText;

    @NotNull
    private final String increasePartySizeSingularDisclaimerText;

    @NotNull
    private final String infantCategoryLegendPlural;

    @NotNull
    private final String infantCategoryLegendSingular;

    @NotNull
    private final String infantCategoryText;

    @NotNull
    private final String joinWalkUpListDefaultPartySizeDisclaimer;

    @NotNull
    private final String joinWalkUpListEstimatedWaitTimeText;

    @NotNull
    private final String joinWalkUpListExceededWaitTimeMessage;

    @NotNull
    private final String joinWalkUpListMessage;

    @NotNull
    private final String joinWalkUpListOnlyOneAllowedText;

    @NotNull
    private final String joinWalkUpListTitle;

    @Nullable
    private final String joinWalkupListAtCapacityMessage;

    @Nullable
    private final String joinWalkupListAtCapacityTitle;

    @NotNull
    private final String joinWalkupListPartySizeDisclaimer;

    @NotNull
    private final String locationServicesTurnedOffSectionTitle;

    @NotNull
    private final String locationServicesTurnedOffText;

    @NotNull
    private final String locationServicesTurnedOffTitle;

    @NotNull
    private final String maxCapacityErrorMessage;

    @NotNull
    private final String maxCapacityErrorTitle;

    @NotNull
    private final String nonUSPhoneNumberDisclaimerText;

    @Nullable
    private final String notificationInlineMessage;

    @Nullable
    private final String notificationsModuleNotificationsEnabledIcon;

    @Nullable
    private final String notificationsModuleNotificationsEnabledReminder;

    @Nullable
    private final String notificationsModulePrivacyRights;

    @Nullable
    private final String notificationsModuleSmsDisclaimer;

    @Nullable
    private final String notificationsModuleSmsIcon;

    @Nullable
    private final String notificationsModuleSmsReminder;

    @Nullable
    private final String notificationsModuleTitle;

    @NotNull
    private final String partySizeText;

    @NotNull
    private final String preciseLocationOffCTA;

    @NotNull
    private final String preciseLocationOffMessage;

    @NotNull
    private final String preciseLocationOffTitle;

    @NotNull
    private final String qrCodeGuestAlreadyOnListMessage;

    @NotNull
    private final String qrCodeGuestAlreadyOnListTitle;

    @NotNull
    private final String questionnaireIncreasePartySizeDisclaimerText;

    @Nullable
    private final String submitHalfStackCancelCTA;

    @Nullable
    private final String submitHalfStackConfirmCTA;

    @Nullable
    private final String submitHalfStackMessage;

    @NotNull
    private final String tableIsReadyMessageText;

    @NotNull
    private final String tableIsReadyMessageTitle;

    @NotNull
    private final String unableToModifyCancelReservationText;

    @NotNull
    private final String waitTimeExceedsMaxTimeText;

    @NotNull
    private final String waitTimesErrorDueToLocationClosedMessage;

    @NotNull
    private final String waitTimesErrorDueToLocationClosedTitle;

    @NotNull
    private final String waitTimesErrorDueToPartySizeAndCapacityMessage;

    @NotNull
    private final String waitTimesErrorDueToPartySizeAndCapacityTitle;

    @NotNull
    private final String waitTimesErrorDueToWalkupDisabledMessage;

    @NotNull
    private final String waitTimesErrorDueToWalkupDisabledTitle;

    @NotNull
    private final String waitTimesErrorMessage;

    @NotNull
    private final String waitTimesErrorTitle;

    @NotNull
    private final String walkupConfirmationMessage;

    @NotNull
    private final String walkupConfirmationTitle;

    @NotNull
    private final String walkupConfirmationWaitTimeDecreasedDisclaimer;

    @NotNull
    private final String walkupConfirmationWaitTimeIncreasedDisclaimer;

    @NotNull
    private final String walkupConfirmationWaitTimesChangedMessage;

    @NotNull
    private final String walkupListCapacityMessage;

    @NotNull
    private final String walkupListGenericErrorMessage;

    @NotNull
    private final String walkupListGenericErrorTitle;

    @NotNull
    private final String walkupListLocationsNotAcceptingWalkupsDisclaimer;

    @NotNull
    private final String walkupListMoveCloserMessage;

    @NotNull
    private final String walkupPartyMixAddGuestsDisclaimer;

    @NotNull
    private final String walkupReservationTooFarAlertMessage;

    @NotNull
    private final String walkupReservationTooFarAlertTitle;

    public DynamicContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @NotNull String str24, @NotNull String str25, @NotNull String str26, @NotNull String str27, @NotNull String str28, @NotNull String str29, @NotNull String str30, @NotNull String str31, @NotNull String str32, @NotNull String str33, @NotNull String str34, @NotNull String str35, @NotNull String str36, @NotNull String str37, @NotNull String str38, @NotNull String str39, @NotNull String str40, @NotNull String str41, @NotNull String str42, @NotNull String str43, @NotNull String str44, @NotNull String str45, @NotNull String str46, @NotNull String str47, @NotNull String str48, @NotNull String str49, @NotNull String str50, @NotNull String str51, @NotNull String str52, @NotNull String str53, @NotNull String str54, @NotNull String str55, @NotNull String str56, @NotNull String str57, @NotNull String str58, @NotNull String str59, @NotNull String str60, @NotNull String str61, @NotNull String str62, @NotNull String str63, @NotNull String str64, @NotNull String str65, @NotNull String str66, @NotNull String str67, @NotNull String str68, @NotNull String str69, @NotNull String str70, @NotNull String str71, @NotNull String str72, @NotNull String str73, @NotNull String str74, @NotNull String str75, @NotNull String str76, @NotNull String str77, @NotNull String str78, @NotNull String str79, @NotNull String str80, @NotNull String str81, @NotNull String str82, @NotNull String str83, @NotNull String str84, @NotNull String str85, @Nullable String str86, @Nullable String str87, @Nullable String str88, @Nullable String str89, @Nullable String str90, @Nullable String str91, @Nullable String str92, @Nullable String str93, @Nullable String str94, @Nullable String str95, @Nullable String str96, @Nullable String str97, @Nullable String str98, @Nullable String str99) {
        Intrinsics.checkNotNullParameter(str, "questionnaireIncreasePartySizeDisclaimerText");
        Intrinsics.checkNotNullParameter(str2, "defaultGratuityIncludedDisclaimerText");
        Intrinsics.checkNotNullParameter(str3, "gratuityIncludedDisclaimerText");
        Intrinsics.checkNotNullParameter(str4, "partySizeText");
        Intrinsics.checkNotNullParameter(str5, "adultCategoryText");
        Intrinsics.checkNotNullParameter(str6, "childCategoryText");
        Intrinsics.checkNotNullParameter(str7, "infantCategoryText");
        Intrinsics.checkNotNullParameter(str8, "enterPhoneNumberText");
        Intrinsics.checkNotNullParameter(str9, "contactInformationDisclaimerText");
        Intrinsics.checkNotNullParameter(str10, "nonUSPhoneNumberDisclaimerText");
        Intrinsics.checkNotNullParameter(str11, "confirmationTitleText");
        Intrinsics.checkNotNullParameter(str12, "confirmationFullText");
        Intrinsics.checkNotNullParameter(str13, "confirmationSMSAndPushNotificationEnabledText");
        Intrinsics.checkNotNullParameter(str14, "confirmationWithPhoneNumberFullText");
        Intrinsics.checkNotNullParameter(str15, "confirmationPushNotificationOnlyEnabledText");
        Intrinsics.checkNotNullParameter(str16, "confirmationNoSMSNoPushNotificationEnabledText");
        Intrinsics.checkNotNullParameter(str17, "adultCategoryLegendSingular");
        Intrinsics.checkNotNullParameter(str18, "adultCategoryLegendPlural");
        Intrinsics.checkNotNullParameter(str19, "childCategoryLegendSingular");
        Intrinsics.checkNotNullParameter(str20, "childCategoryLegendPlural");
        Intrinsics.checkNotNullParameter(str21, "infantCategoryLegendSingular");
        Intrinsics.checkNotNullParameter(str22, "infantCategoryLegendPlural");
        Intrinsics.checkNotNullParameter(str23, "checkinDisabledText");
        Intrinsics.checkNotNullParameter(str24, "checkinDisabledSectionTitle");
        Intrinsics.checkNotNullParameter(str25, "checkinDisabledTitle");
        Intrinsics.checkNotNullParameter(str26, "locationServicesTurnedOffText");
        Intrinsics.checkNotNullParameter(str27, "locationServicesTurnedOffTitle");
        Intrinsics.checkNotNullParameter(str28, "locationServicesTurnedOffSectionTitle");
        Intrinsics.checkNotNullParameter(str29, "distanceInMetersMessageText");
        Intrinsics.checkNotNullParameter(str30, "distanceInMetersMessageTitle");
        Intrinsics.checkNotNullParameter(str31, "alreadyCheckedinMessageTitle");
        Intrinsics.checkNotNullParameter(str32, "alreadyCheckedinMessageText");
        Intrinsics.checkNotNullParameter(str33, "tableIsReadyMessageTitle");
        Intrinsics.checkNotNullParameter(str34, "tableIsReadyMessageText");
        Intrinsics.checkNotNullParameter(str35, "checkinOutOfWindowText");
        Intrinsics.checkNotNullParameter(str36, "checkinWithinWindowText");
        Intrinsics.checkNotNullParameter(str37, "checkinWithinWindowOutOfRangeText");
        Intrinsics.checkNotNullParameter(str38, "checkinLateWindowText");
        Intrinsics.checkNotNullParameter(str39, "unableToModifyCancelReservationText");
        Intrinsics.checkNotNullParameter(str40, "guestAlreadyAddedToWaitListText");
        Intrinsics.checkNotNullParameter(str41, "waitTimeExceedsMaxTimeText");
        Intrinsics.checkNotNullParameter(str42, "joinWalkUpListTitle");
        Intrinsics.checkNotNullParameter(str43, "joinWalkUpListMessage");
        Intrinsics.checkNotNullParameter(str44, "joinWalkupListPartySizeDisclaimer");
        Intrinsics.checkNotNullParameter(str45, "joinWalkUpListEstimatedWaitTimeText");
        Intrinsics.checkNotNullParameter(str46, "joinWalkUpListOnlyOneAllowedText");
        Intrinsics.checkNotNullParameter(str47, "joinWalkUpListDefaultPartySizeDisclaimer");
        Intrinsics.checkNotNullParameter(str48, "joinWalkUpListExceededWaitTimeMessage");
        Intrinsics.checkNotNullParameter(str49, "cancelWalkupTitle");
        Intrinsics.checkNotNullParameter(str50, "cancelWalkUpMessage");
        Intrinsics.checkNotNullParameter(str51, "conflictingWalkUpTitle");
        Intrinsics.checkNotNullParameter(str52, "conflictingWalkUpMessage");
        Intrinsics.checkNotNullParameter(str53, "maxCapacityErrorTitle");
        Intrinsics.checkNotNullParameter(str54, "maxCapacityErrorMessage");
        Intrinsics.checkNotNullParameter(str55, "walkupListLocationsNotAcceptingWalkupsDisclaimer");
        Intrinsics.checkNotNullParameter(str56, "walkupListMoveCloserMessage");
        Intrinsics.checkNotNullParameter(str57, "walkupListCapacityMessage");
        Intrinsics.checkNotNullParameter(str58, "walkupPartyMixAddGuestsDisclaimer");
        Intrinsics.checkNotNullParameter(str59, "walkupConfirmationTitle");
        Intrinsics.checkNotNullParameter(str60, "walkupConfirmationMessage");
        Intrinsics.checkNotNullParameter(str61, "walkupConfirmationWaitTimesChangedMessage");
        Intrinsics.checkNotNullParameter(str62, "walkupConfirmationWaitTimeIncreasedDisclaimer");
        Intrinsics.checkNotNullParameter(str63, "walkupConfirmationWaitTimeDecreasedDisclaimer");
        Intrinsics.checkNotNullParameter(str64, "waitTimesErrorTitle");
        Intrinsics.checkNotNullParameter(str65, "waitTimesErrorMessage");
        Intrinsics.checkNotNullParameter(str66, "waitTimesErrorDueToPartySizeAndCapacityTitle");
        Intrinsics.checkNotNullParameter(str67, "waitTimesErrorDueToPartySizeAndCapacityMessage");
        Intrinsics.checkNotNullParameter(str68, "waitTimesErrorDueToLocationClosedTitle");
        Intrinsics.checkNotNullParameter(str69, "waitTimesErrorDueToLocationClosedMessage");
        Intrinsics.checkNotNullParameter(str70, "waitTimesErrorDueToWalkupDisabledTitle");
        Intrinsics.checkNotNullParameter(str71, "waitTimesErrorDueToWalkupDisabledMessage");
        Intrinsics.checkNotNullParameter(str72, "qrCodeGuestAlreadyOnListTitle");
        Intrinsics.checkNotNullParameter(str73, "qrCodeGuestAlreadyOnListMessage");
        Intrinsics.checkNotNullParameter(str74, "walkupReservationTooFarAlertTitle");
        Intrinsics.checkNotNullParameter(str75, "walkupReservationTooFarAlertMessage");
        Intrinsics.checkNotNullParameter(str76, "walkupListGenericErrorTitle");
        Intrinsics.checkNotNullParameter(str77, "walkupListGenericErrorMessage");
        Intrinsics.checkNotNullParameter(str78, "increasePartySizeMultipleGuestsDisclaimerText");
        Intrinsics.checkNotNullParameter(str79, "increasePartySizeOneGuestDisclaimerText");
        Intrinsics.checkNotNullParameter(str80, "increasePartySizeDisclaimerText");
        Intrinsics.checkNotNullParameter(str81, "increasePartySizeSingularDisclaimerText");
        Intrinsics.checkNotNullParameter(str82, "allergyOptionsShortDisclaimerText");
        Intrinsics.checkNotNullParameter(str83, "preciseLocationOffTitle");
        Intrinsics.checkNotNullParameter(str84, "preciseLocationOffMessage");
        Intrinsics.checkNotNullParameter(str85, "preciseLocationOffCTA");
        this.questionnaireIncreasePartySizeDisclaimerText = str;
        this.defaultGratuityIncludedDisclaimerText = str2;
        this.gratuityIncludedDisclaimerText = str3;
        this.partySizeText = str4;
        this.adultCategoryText = str5;
        this.childCategoryText = str6;
        this.infantCategoryText = str7;
        this.enterPhoneNumberText = str8;
        this.contactInformationDisclaimerText = str9;
        this.nonUSPhoneNumberDisclaimerText = str10;
        this.confirmationTitleText = str11;
        this.confirmationFullText = str12;
        this.confirmationSMSAndPushNotificationEnabledText = str13;
        this.confirmationWithPhoneNumberFullText = str14;
        this.confirmationPushNotificationOnlyEnabledText = str15;
        this.confirmationNoSMSNoPushNotificationEnabledText = str16;
        this.adultCategoryLegendSingular = str17;
        this.adultCategoryLegendPlural = str18;
        this.childCategoryLegendSingular = str19;
        this.childCategoryLegendPlural = str20;
        this.infantCategoryLegendSingular = str21;
        this.infantCategoryLegendPlural = str22;
        this.checkinDisabledText = str23;
        this.checkinDisabledSectionTitle = str24;
        this.checkinDisabledTitle = str25;
        this.locationServicesTurnedOffText = str26;
        this.locationServicesTurnedOffTitle = str27;
        this.locationServicesTurnedOffSectionTitle = str28;
        this.distanceInMetersMessageText = str29;
        this.distanceInMetersMessageTitle = str30;
        this.alreadyCheckedinMessageTitle = str31;
        this.alreadyCheckedinMessageText = str32;
        this.tableIsReadyMessageTitle = str33;
        this.tableIsReadyMessageText = str34;
        this.checkinOutOfWindowText = str35;
        this.checkinWithinWindowText = str36;
        this.checkinWithinWindowOutOfRangeText = str37;
        this.checkinLateWindowText = str38;
        this.unableToModifyCancelReservationText = str39;
        this.guestAlreadyAddedToWaitListText = str40;
        this.waitTimeExceedsMaxTimeText = str41;
        this.joinWalkUpListTitle = str42;
        this.joinWalkUpListMessage = str43;
        this.joinWalkupListPartySizeDisclaimer = str44;
        this.joinWalkUpListEstimatedWaitTimeText = str45;
        this.joinWalkUpListOnlyOneAllowedText = str46;
        this.joinWalkUpListDefaultPartySizeDisclaimer = str47;
        this.joinWalkUpListExceededWaitTimeMessage = str48;
        this.cancelWalkupTitle = str49;
        this.cancelWalkUpMessage = str50;
        this.conflictingWalkUpTitle = str51;
        this.conflictingWalkUpMessage = str52;
        this.maxCapacityErrorTitle = str53;
        this.maxCapacityErrorMessage = str54;
        this.walkupListLocationsNotAcceptingWalkupsDisclaimer = str55;
        this.walkupListMoveCloserMessage = str56;
        this.walkupListCapacityMessage = str57;
        this.walkupPartyMixAddGuestsDisclaimer = str58;
        this.walkupConfirmationTitle = str59;
        this.walkupConfirmationMessage = str60;
        this.walkupConfirmationWaitTimesChangedMessage = str61;
        this.walkupConfirmationWaitTimeIncreasedDisclaimer = str62;
        this.walkupConfirmationWaitTimeDecreasedDisclaimer = str63;
        this.waitTimesErrorTitle = str64;
        this.waitTimesErrorMessage = str65;
        this.waitTimesErrorDueToPartySizeAndCapacityTitle = str66;
        this.waitTimesErrorDueToPartySizeAndCapacityMessage = str67;
        this.waitTimesErrorDueToLocationClosedTitle = str68;
        this.waitTimesErrorDueToLocationClosedMessage = str69;
        this.waitTimesErrorDueToWalkupDisabledTitle = str70;
        this.waitTimesErrorDueToWalkupDisabledMessage = str71;
        this.qrCodeGuestAlreadyOnListTitle = str72;
        this.qrCodeGuestAlreadyOnListMessage = str73;
        this.walkupReservationTooFarAlertTitle = str74;
        this.walkupReservationTooFarAlertMessage = str75;
        this.walkupListGenericErrorTitle = str76;
        this.walkupListGenericErrorMessage = str77;
        this.increasePartySizeMultipleGuestsDisclaimerText = str78;
        this.increasePartySizeOneGuestDisclaimerText = str79;
        this.increasePartySizeDisclaimerText = str80;
        this.increasePartySizeSingularDisclaimerText = str81;
        this.allergyOptionsShortDisclaimerText = str82;
        this.preciseLocationOffTitle = str83;
        this.preciseLocationOffMessage = str84;
        this.preciseLocationOffCTA = str85;
        this.joinWalkupListAtCapacityTitle = str86;
        this.joinWalkupListAtCapacityMessage = str87;
        this.notificationsModuleTitle = str88;
        this.notificationsModuleNotificationsEnabledReminder = str89;
        this.notificationsModuleNotificationsEnabledIcon = str90;
        this.notificationsModuleSmsReminder = str91;
        this.notificationsModuleSmsIcon = str92;
        this.notificationsModuleSmsDisclaimer = str93;
        this.notificationsModulePrivacyRights = str94;
        this.submitHalfStackMessage = str95;
        this.submitHalfStackConfirmCTA = str96;
        this.submitHalfStackCancelCTA = str97;
        this.contactInlineMessage = str98;
        this.notificationInlineMessage = str99;
    }

    @NotNull
    public final String getAdultCategoryLegendPlural() {
        return this.adultCategoryLegendPlural;
    }

    @NotNull
    public final String getAdultCategoryLegendSingular() {
        return this.adultCategoryLegendSingular;
    }

    @NotNull
    public final String getAdultCategoryText() {
        return this.adultCategoryText;
    }

    @NotNull
    public final String getAllergyOptionsShortDisclaimerText() {
        return this.allergyOptionsShortDisclaimerText;
    }

    @NotNull
    public final String getAlreadyCheckedinMessageText() {
        return this.alreadyCheckedinMessageText;
    }

    @NotNull
    public final String getAlreadyCheckedinMessageTitle() {
        return this.alreadyCheckedinMessageTitle;
    }

    @NotNull
    public final String getCancelWalkUpMessage() {
        return this.cancelWalkUpMessage;
    }

    @NotNull
    public final String getCancelWalkupTitle() {
        return this.cancelWalkupTitle;
    }

    @NotNull
    public final String getCheckinDisabledSectionTitle() {
        return this.checkinDisabledSectionTitle;
    }

    @NotNull
    public final String getCheckinDisabledText() {
        return this.checkinDisabledText;
    }

    @NotNull
    public final String getCheckinDisabledTitle() {
        return this.checkinDisabledTitle;
    }

    @NotNull
    public final String getCheckinLateWindowText() {
        return this.checkinLateWindowText;
    }

    @NotNull
    public final String getCheckinOutOfWindowText() {
        return this.checkinOutOfWindowText;
    }

    @NotNull
    public final String getCheckinWithinWindowOutOfRangeText() {
        return this.checkinWithinWindowOutOfRangeText;
    }

    @NotNull
    public final String getCheckinWithinWindowText() {
        return this.checkinWithinWindowText;
    }

    @NotNull
    public final String getChildCategoryLegendPlural() {
        return this.childCategoryLegendPlural;
    }

    @NotNull
    public final String getChildCategoryLegendSingular() {
        return this.childCategoryLegendSingular;
    }

    @NotNull
    public final String getChildCategoryText() {
        return this.childCategoryText;
    }

    @NotNull
    public final String getConfirmationFullText() {
        return this.confirmationFullText;
    }

    @NotNull
    public final String getConfirmationNoSMSNoPushNotificationEnabledText() {
        return this.confirmationNoSMSNoPushNotificationEnabledText;
    }

    @NotNull
    public final String getConfirmationPushNotificationOnlyEnabledText() {
        return this.confirmationPushNotificationOnlyEnabledText;
    }

    @NotNull
    public final String getConfirmationSMSAndPushNotificationEnabledText() {
        return this.confirmationSMSAndPushNotificationEnabledText;
    }

    @NotNull
    public final String getConfirmationTitleText() {
        return this.confirmationTitleText;
    }

    @NotNull
    public final String getConfirmationWithPhoneNumberFullText() {
        return this.confirmationWithPhoneNumberFullText;
    }

    @NotNull
    public final String getConflictingWalkUpMessage() {
        return this.conflictingWalkUpMessage;
    }

    @NotNull
    public final String getConflictingWalkUpTitle() {
        return this.conflictingWalkUpTitle;
    }

    @NotNull
    public final String getContactInformationDisclaimerText() {
        return this.contactInformationDisclaimerText;
    }

    @Nullable
    public final String getContactInlineMessage() {
        return this.contactInlineMessage;
    }

    @NotNull
    public final String getDefaultGratuityIncludedDisclaimerText() {
        return this.defaultGratuityIncludedDisclaimerText;
    }

    @NotNull
    public final String getDistanceInMetersMessageText() {
        return this.distanceInMetersMessageText;
    }

    @NotNull
    public final String getDistanceInMetersMessageTitle() {
        return this.distanceInMetersMessageTitle;
    }

    @NotNull
    public final String getEnterPhoneNumberText() {
        return this.enterPhoneNumberText;
    }

    @NotNull
    public final String getGratuityIncludedDisclaimerText() {
        return this.gratuityIncludedDisclaimerText;
    }

    @NotNull
    public final String getGuestAlreadyAddedToWaitListText() {
        return this.guestAlreadyAddedToWaitListText;
    }

    @NotNull
    public final String getIncreasePartySizeDisclaimerText() {
        return this.increasePartySizeDisclaimerText;
    }

    @NotNull
    public final String getIncreasePartySizeMultipleGuestsDisclaimerText() {
        return this.increasePartySizeMultipleGuestsDisclaimerText;
    }

    @NotNull
    public final String getIncreasePartySizeOneGuestDisclaimerText() {
        return this.increasePartySizeOneGuestDisclaimerText;
    }

    @NotNull
    public final String getIncreasePartySizeSingularDisclaimerText() {
        return this.increasePartySizeSingularDisclaimerText;
    }

    @NotNull
    public final String getInfantCategoryLegendPlural() {
        return this.infantCategoryLegendPlural;
    }

    @NotNull
    public final String getInfantCategoryLegendSingular() {
        return this.infantCategoryLegendSingular;
    }

    @NotNull
    public final String getInfantCategoryText() {
        return this.infantCategoryText;
    }

    @NotNull
    public final String getJoinWalkUpListDefaultPartySizeDisclaimer() {
        return this.joinWalkUpListDefaultPartySizeDisclaimer;
    }

    @NotNull
    public final String getJoinWalkUpListEstimatedWaitTimeText() {
        return this.joinWalkUpListEstimatedWaitTimeText;
    }

    @NotNull
    public final String getJoinWalkUpListExceededWaitTimeMessage() {
        return this.joinWalkUpListExceededWaitTimeMessage;
    }

    @NotNull
    public final String getJoinWalkUpListMessage() {
        return this.joinWalkUpListMessage;
    }

    @NotNull
    public final String getJoinWalkUpListOnlyOneAllowedText() {
        return this.joinWalkUpListOnlyOneAllowedText;
    }

    @NotNull
    public final String getJoinWalkUpListTitle() {
        return this.joinWalkUpListTitle;
    }

    @Nullable
    public final String getJoinWalkupListAtCapacityMessage() {
        return this.joinWalkupListAtCapacityMessage;
    }

    @Nullable
    public final String getJoinWalkupListAtCapacityTitle() {
        return this.joinWalkupListAtCapacityTitle;
    }

    @NotNull
    public final String getJoinWalkupListPartySizeDisclaimer() {
        return this.joinWalkupListPartySizeDisclaimer;
    }

    @NotNull
    public final String getLocationServicesTurnedOffSectionTitle() {
        return this.locationServicesTurnedOffSectionTitle;
    }

    @NotNull
    public final String getLocationServicesTurnedOffText() {
        return this.locationServicesTurnedOffText;
    }

    @NotNull
    public final String getLocationServicesTurnedOffTitle() {
        return this.locationServicesTurnedOffTitle;
    }

    @NotNull
    public final String getMaxCapacityErrorMessage() {
        return this.maxCapacityErrorMessage;
    }

    @NotNull
    public final String getMaxCapacityErrorTitle() {
        return this.maxCapacityErrorTitle;
    }

    @NotNull
    public final String getNonUSPhoneNumberDisclaimerText() {
        return this.nonUSPhoneNumberDisclaimerText;
    }

    @Nullable
    public final String getNotificationInlineMessage() {
        return this.notificationInlineMessage;
    }

    @Nullable
    public final String getNotificationsModuleNotificationsEnabledIcon() {
        return this.notificationsModuleNotificationsEnabledIcon;
    }

    @Nullable
    public final String getNotificationsModuleNotificationsEnabledReminder() {
        return this.notificationsModuleNotificationsEnabledReminder;
    }

    @Nullable
    public final String getNotificationsModulePrivacyRights() {
        return this.notificationsModulePrivacyRights;
    }

    @Nullable
    public final String getNotificationsModuleSmsDisclaimer() {
        return this.notificationsModuleSmsDisclaimer;
    }

    @Nullable
    public final String getNotificationsModuleSmsIcon() {
        return this.notificationsModuleSmsIcon;
    }

    @Nullable
    public final String getNotificationsModuleSmsReminder() {
        return this.notificationsModuleSmsReminder;
    }

    @Nullable
    public final String getNotificationsModuleTitle() {
        return this.notificationsModuleTitle;
    }

    @NotNull
    public final String getPartySizeText() {
        return this.partySizeText;
    }

    @NotNull
    public final String getPreciseLocationOffCTA() {
        return this.preciseLocationOffCTA;
    }

    @NotNull
    public final String getPreciseLocationOffMessage() {
        return this.preciseLocationOffMessage;
    }

    @NotNull
    public final String getPreciseLocationOffTitle() {
        return this.preciseLocationOffTitle;
    }

    @NotNull
    public final String getQrCodeGuestAlreadyOnListMessage() {
        return this.qrCodeGuestAlreadyOnListMessage;
    }

    @NotNull
    public final String getQrCodeGuestAlreadyOnListTitle() {
        return this.qrCodeGuestAlreadyOnListTitle;
    }

    @NotNull
    public final String getQuestionnaireIncreasePartySizeDisclaimerText() {
        return this.questionnaireIncreasePartySizeDisclaimerText;
    }

    @Nullable
    public final String getSubmitHalfStackCancelCTA() {
        return this.submitHalfStackCancelCTA;
    }

    @Nullable
    public final String getSubmitHalfStackConfirmCTA() {
        return this.submitHalfStackConfirmCTA;
    }

    @Nullable
    public final String getSubmitHalfStackMessage() {
        return this.submitHalfStackMessage;
    }

    @NotNull
    public final String getTableIsReadyMessageText() {
        return this.tableIsReadyMessageText;
    }

    @NotNull
    public final String getTableIsReadyMessageTitle() {
        return this.tableIsReadyMessageTitle;
    }

    @NotNull
    public final String getUnableToModifyCancelReservationText() {
        return this.unableToModifyCancelReservationText;
    }

    @NotNull
    public final String getWaitTimeExceedsMaxTimeText() {
        return this.waitTimeExceedsMaxTimeText;
    }

    @NotNull
    public final String getWaitTimesErrorDueToLocationClosedMessage() {
        return this.waitTimesErrorDueToLocationClosedMessage;
    }

    @NotNull
    public final String getWaitTimesErrorDueToLocationClosedTitle() {
        return this.waitTimesErrorDueToLocationClosedTitle;
    }

    @NotNull
    public final String getWaitTimesErrorDueToPartySizeAndCapacityMessage() {
        return this.waitTimesErrorDueToPartySizeAndCapacityMessage;
    }

    @NotNull
    public final String getWaitTimesErrorDueToPartySizeAndCapacityTitle() {
        return this.waitTimesErrorDueToPartySizeAndCapacityTitle;
    }

    @NotNull
    public final String getWaitTimesErrorDueToWalkupDisabledMessage() {
        return this.waitTimesErrorDueToWalkupDisabledMessage;
    }

    @NotNull
    public final String getWaitTimesErrorDueToWalkupDisabledTitle() {
        return this.waitTimesErrorDueToWalkupDisabledTitle;
    }

    @NotNull
    public final String getWaitTimesErrorMessage() {
        return this.waitTimesErrorMessage;
    }

    @NotNull
    public final String getWaitTimesErrorTitle() {
        return this.waitTimesErrorTitle;
    }

    @NotNull
    public final String getWalkupConfirmationMessage() {
        return this.walkupConfirmationMessage;
    }

    @NotNull
    public final String getWalkupConfirmationTitle() {
        return this.walkupConfirmationTitle;
    }

    @NotNull
    public final String getWalkupConfirmationWaitTimeDecreasedDisclaimer() {
        return this.walkupConfirmationWaitTimeDecreasedDisclaimer;
    }

    @NotNull
    public final String getWalkupConfirmationWaitTimeIncreasedDisclaimer() {
        return this.walkupConfirmationWaitTimeIncreasedDisclaimer;
    }

    @NotNull
    public final String getWalkupConfirmationWaitTimesChangedMessage() {
        return this.walkupConfirmationWaitTimesChangedMessage;
    }

    @NotNull
    public final String getWalkupListCapacityMessage() {
        return this.walkupListCapacityMessage;
    }

    @NotNull
    public final String getWalkupListGenericErrorMessage() {
        return this.walkupListGenericErrorMessage;
    }

    @NotNull
    public final String getWalkupListGenericErrorTitle() {
        return this.walkupListGenericErrorTitle;
    }

    @NotNull
    public final String getWalkupListLocationsNotAcceptingWalkupsDisclaimer() {
        return this.walkupListLocationsNotAcceptingWalkupsDisclaimer;
    }

    @NotNull
    public final String getWalkupListMoveCloserMessage() {
        return this.walkupListMoveCloserMessage;
    }

    @NotNull
    public final String getWalkupPartyMixAddGuestsDisclaimer() {
        return this.walkupPartyMixAddGuestsDisclaimer;
    }

    @NotNull
    public final String getWalkupReservationTooFarAlertMessage() {
        return this.walkupReservationTooFarAlertMessage;
    }

    @NotNull
    public final String getWalkupReservationTooFarAlertTitle() {
        return this.walkupReservationTooFarAlertTitle;
    }
}

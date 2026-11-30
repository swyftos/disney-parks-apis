package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\bÚ\u0001\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010°\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010±\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010²\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010³\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010½\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010É\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ì\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Í\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ò\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ù\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ü\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Ý\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006ß\u0001"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/CouchbaseResourceConstants;", "", "<init>", "()V", "KEYWORD_MAX_ALLOWED", "", "KEYWORD_EXPIRATION_DATE", "KEYWORD_RENEWABLE_AP_COUNT", "KEYWORD_NUMBER", "KEYWORD_NUM_DAYS", "KEYWORD_START_DATE", "KEYWORD_END_DATE", "CURRENT_ENTITLEMENT", "TOTAL_ENTITLEMENT", "NUM_DAYS", "DEFAULT", "MAIN_ENTRANCE_PASS", "POLICIES_EXCLUDE_LIST", "SUBGROUP_EXCLUDE_LIST", "GROUP_EXCLUDE_LIST", "FILTER_CATEGORIES", "FILTER_PRODUCT_TYPES", "FILTER_SKU", "FILTER_STATUS", "MIN_SECONDS_REFRESH", "TEMPORARY_EXPIRATION_DATE", "MAGIC_MOBILE_BANNER_DAYS_FROM_START", "MAGIC_MOBILE_BANNER_EXCLUDE_LIST", "LEGACY_PASS_CALENDAR_CTA_URL", "ADMISSION_CALENDAR_LABEL", "CHANGE_TICKET_LABEL", "DELETE_PASS_LABEL", "DELETE_TICKET_LABEL", "REASSIGN_PASS_LABEL", "REASSIGN_TICKET_LABEL", "UPGRADE_TICKET_LABEL", "DELETE_PASS_DIALOG_TITLE", "DELETE_TICKET_DIALOG_TITLE", "CANCEL_DIALOG_BUTTON", "CONFIRM_DIALOG_BUTTON", "USE_TICKET_LABEL", "USE_PASS_LABEL", "MAKE_RESERVATION_LABEL", "RESERVE_DAYS_LABEL", "AP_TO_AP_UPGRADE_LABEL", "AP_RENEW_CONGRATS_DESCRIPTION", "AP_RENEW_CONGRATS_TITLE", "AP_RENEW_CTA_BUTTON_LABEL", "AP_RENEW_CTA_BUTTON_URL", "AP_RENEW_CTA_DESCRIPTION", "AP_RENEW_CTA_TITLE", "AP_RENEW_CTA_TITLE_MULTI", "AP_UPGRADE_ADVISOR_DESCRIPTION", "AP_UPGRADE_ADVISOR_MESSAGE", "AP_UPGRADE_ADVISOR_TITLE", "AP_UPGRADE_CTA_BUTTON_LABEL", "AP_UPGRADE_CTA_DESCRIPTION1", "AP_UPGRADE_CTA_DESCRIPTION2", "AP_UPGRADE_CTA_DISCLAIMER", "AP_UPGRADE_CTA_RESTRICTION", "AP_UPGRADE_CTA_TITLE", "DISCLAIMER_ANNUAL_PASS", "DISCLAIMER_NBA_EXPERIENCE", "DISCLAIMER_SPECIAL_EVENT", "DISCLAIMER_PARKING", "DISCLAIMER_THEME_PARK", "DISCLAIMER_WATER_PARK", "DISCLAIMER_MAIN_ENTRANCE_PASS", "EMPTY_TICKETS_AND_PASSES_MESSAGE", "AGE_GROUP_ADULT", "AGE_GROUP_ADULT_ACCESSIBILITY", "AGE_GROUP_ALL_AGES", "AGE_GROUP_ALL_AGES_ACCESSIBILITY", "AGE_GROUP_CHILD", "AGE_GROUP_CHILD_ACCESSIBILITY", "DAYS_FORMATTER", "DAYS_REMAINING_LABEL", "EXPIRES_DATE_LABEL", "TEMPORARY_EXPIRES_DATE_LABEL", "ONE_DAY", "NO_DAYS", "PAGINATION_FORMATTER", "VALID_DATE_LABEL", "VALID_RANGE_FORMATTER", "VALID_RANGE_LABEL", "VALID_THROUGH_LABEL", "RESORT_PACKAGE_ENTITLEMENT_LABEL", "PREFIX_ADD_ON_LABEL", "PREFIX_ADD_ON_MULTI_LABEL", "NETWORK_CONNECTION_ENTITLEMENT", "NO_INTERNET_ERROR_MESSAGE", "DELETE_ERROR_MESSAGE", "DELETE_ERROR_MESSAGE_NUMBER", "LOADING_LABEL", "BOTTOM_BARCODE_DESCRIPTION", "NAVIGATION_TITLE", "PULL_TO_REFRESH_TITLE", "BUY_ANNUAL_PASSES_NAVIGATION_CTA", "BUY_TICKETS_NAVIGATION_CTA", "LINK_TICKETS_AND_PASSES", "OPEN_MENU_ACCESSIBILITY_LABEL", "CLOSE_MENU_ACCESSIBILITY_LABEL", "BACK_NAVIGATION_ACCESSIBILITY_LABEL", "REFRESH_PROGRESS_ACCESSIBILITY_LABEL", "RESERVATIONS_TITLE", "RESERVATIONS_DETAILS", "RESERVATIONS_DETAILS_RESERVATIONS_EMPTY_MESSAGE", "RESERVATIONS_PARK_NAME_DLR", "RESERVATIONS_PARK_NAME_DCA", "RESERVATIONS_PARK_NAME_ALL", "RESERVATION_EDIT_BUTTON_TEXT", "RESERVATION_INELIGIBLE_MESSAGE", "RESERVATION_VIEW_OR_CANCEL_BUTTON", "RESERVATION_SERVICE_UNAVAILABLE_MESSAGE", "BLOCKED_STATUS_HEADER", "BLOCKED_STATUS_MESSAGING", "PASSPORT_DETAIL_TITLE", "MAIN_ENTRANCE_PASS_DETAIL_TITLE", "PASSPORT_DETAIL_ITEM_TITLE1", "PASSPORT_DETAIL_ITEM_DESCRIPTION1", "PASSPORT_DETAIL_ITEM_TITLE2", "PASSPORT_DETAIL_ITEM_DESCRIPTION2", "PASSPORT_DETAIL_ITEM_TITLE3", "PASSPORT_DETAIL_ITEM_DESCRIPTION3", "BLOCKOUT_CALENDAR_GOOD_TO_GO", "BLOCKOUT_CALENDAR_BLOCKED_OUT", "BLOCKOUT_CALENDAR_LEGEND_INFO_TEXT", "BLOCKOUT_CALENDAR_TITLE", "NO_BLOCKOUT_DATES_OR_RESERVATIONS", "REASSIGN_DESCRIPTION", "GUEST_BLOCKED_FOR_TRANSFER", "BLOCKED_FOR_TRANSFER_DUE_TO_FP_BOOKING", "RECIPIENT_TOO_MANY_TICKERATED_TICKETS", "RECIPIENT_SAME_AS_OWNER", "OTHER_ERROR", "LINKING_PROGRESS_LABEL", "EPCOT_AFTER_4", "SIGNATURE_PLUS", "PLATINUM", "PLATINUM_PLUS", "WATER_PARKS", "WATER_PARKS_AFTER_2", "SEE_IMPORTANT_DETAILS_LABEL", "MEP_REPLACEMENT_LABEL", "MEP_PRINT_TICKET_MESSAGE", "MEP_PRINT_TICKET_DESCRIPTION", "MEP_PARK_ENTRY_MESSAGE", "MEP_PARK_ENTRY_DESCRIPTION", "EXCH_CERT_DAYS_REMAINING_LABEL", "EXCH_CERT_TEXT_COLOR", "MEP_CALENDAR_LABEL", "MAKE_PARK_RESERVATION_LABEL", "MAKE_PARK_RESERVATION_URL", "ICON", "TITLE", "HEADER", "DESCRIPTION", "BUTTON_LABEL", "BUTTON_URL", "FOOTER", "WALLET_LABEL_ANDROID", "ACTIVATE_BY_LABEL", "THEME_PARKS_LABEL", "THEME_PARK_DAY_REMAINING_LABEL", "THEME_PARK_DAYS_REMAINING_LABEL", "THEME_PARK_NO_DAYS_REMAINING_LABEL", "WPS_OGA_LABEL", "WPS_OGA_VISIT_REMAINING_LABEL", "WPS_OGA_VISITS_REMAINING_LABEL", "WPS_OGA_NO_VISITS_REMAINING_LABEL", "WP_LABEL", "WP_DAY_REMAINING_LABEL", "WP_DAYS_REMAINING_LABEL", "WP_NO_DAYS_REMAINING_LABEL", "SKUS", "PRODUCT_INSTANCES", "OGA_LABEL", "OGA_VISIT_REMAINING_LABEL", "OGA_VISITS_REMAINING_LABEL", "OGA_NO_VISITS_REMAINING_LABEL", "FUTURE_VALID_START_DATE", "NO_DAYS_REMAINING", "USED_TICKET", "EXPIRED_TICKET", "USED_TIME_LABEL", "USED_TIMES_LABEL", "KEYWORD_USE_COUNT", "PARK_HOURS_LABEL", "CATEGORIES", "SINGLE_RESERVATION_HEADER", "MULTIPLE_RESERVATIONS_HEADER", "STARTING_AT", "NO_RESERVATIONS", "PARKS", "NAME", "IMAGE_URL", "SINGLE_ADMISSION_HEADER", "MULTIPLE_ADMISSION_HEADER", "NO_ADMISSIONS", "URL", "USED_DATE_ICON", "USED_DATE_LABEL", "MISSED_DATE_ICON", "MISSED_DATE_LABEL", "REBOOK", "ALERT_ICON", "WITHOUT_END_DATE_LINK_TEXT", "WITH_END_DATE_LINK_TEXT", "WITHOUT_END_DATE_MESSAGE", "WITH_END_DATE_MESSAGE", "LINK_URL", "LEGACY_ADMISSION_CALENDAR_LABEL", "LEGACY_PASSES_LIST", "AP_UPGRADE_FILTER", "USED_TIMES_FOR_TNP", "AP_RENEWALS_CONNECTED_GUESTS", "UPGRADE_PASS_DURING_RENEWAL_WINDOW", "STANDARDIZED_POLICY_FORMAT", "CERT_WALLET_CTA_OR_MODULE", "BARCODE_BELOW_POLICIES", "HIDE_PARK_RESERVATION_SHARED_ENTITLEMENTS", "HIDE_MRM_FOR_SHARED_ENTITLEMENTS", "MEDIA_READINESS_MODULE", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class CouchbaseResourceConstants {

    @NotNull
    public static final String ACTIVATE_BY_LABEL = "activateByLabel";

    @NotNull
    public static final String ADMISSION_CALENDAR_LABEL = "admissionCalendarLabel";

    @NotNull
    public static final String AGE_GROUP_ADULT = "ageGroupAdult";

    @NotNull
    public static final String AGE_GROUP_ADULT_ACCESSIBILITY = "ageGroupAdultAccessibility";

    @NotNull
    public static final String AGE_GROUP_ALL_AGES = "ageGroupAllAges";

    @NotNull
    public static final String AGE_GROUP_ALL_AGES_ACCESSIBILITY = "ageGroupAllAgesAccessibility";

    @NotNull
    public static final String AGE_GROUP_CHILD = "ageGroupChild";

    @NotNull
    public static final String AGE_GROUP_CHILD_ACCESSIBILITY = "ageGroupChildAccessibility";

    @NotNull
    public static final String ALERT_ICON = "alertIcon";

    @NotNull
    public static final String AP_RENEWALS_CONNECTED_GUESTS = "apRenewalsConnectedGuests";

    @NotNull
    public static final String AP_RENEW_CONGRATS_DESCRIPTION = "apRenewCongratsDescription";

    @NotNull
    public static final String AP_RENEW_CONGRATS_TITLE = "apRenewCongratsTitle";

    @NotNull
    public static final String AP_RENEW_CTA_BUTTON_LABEL = "apRenewCTAButtonLabel";

    @NotNull
    public static final String AP_RENEW_CTA_BUTTON_URL = "apRenewCTAButtonUrl";

    @NotNull
    public static final String AP_RENEW_CTA_DESCRIPTION = "apRenewCTADescription";

    @NotNull
    public static final String AP_RENEW_CTA_TITLE = "apRenewCTATitle";

    @NotNull
    public static final String AP_RENEW_CTA_TITLE_MULTI = "apRenewCTATitleMulti";

    @NotNull
    public static final String AP_TO_AP_UPGRADE_LABEL = "apToAPUpgradeLabel";

    @NotNull
    public static final String AP_UPGRADE_ADVISOR_DESCRIPTION = "apUpgradeAdvisorDescription";

    @NotNull
    public static final String AP_UPGRADE_ADVISOR_MESSAGE = "apUpgradeAdvisorMessage";

    @NotNull
    public static final String AP_UPGRADE_ADVISOR_TITLE = "apUpgradeAdvisorTitle";

    @NotNull
    public static final String AP_UPGRADE_CTA_BUTTON_LABEL = "apUpgradeCTAButtonLabel";

    @NotNull
    public static final String AP_UPGRADE_CTA_DESCRIPTION1 = "apUpgradeCTADescription1";

    @NotNull
    public static final String AP_UPGRADE_CTA_DESCRIPTION2 = "apUpgradeCTADescription2";

    @NotNull
    public static final String AP_UPGRADE_CTA_DISCLAIMER = "apUpgradeCTADisclaimer";

    @NotNull
    public static final String AP_UPGRADE_CTA_RESTRICTION = "apUpgradeCTARestriction";

    @NotNull
    public static final String AP_UPGRADE_CTA_TITLE = "apUpgradeCTATitle";

    @NotNull
    public static final String AP_UPGRADE_FILTER = "apUpgradeFilter";

    @NotNull
    public static final String BACK_NAVIGATION_ACCESSIBILITY_LABEL = "backNavigationAccessibilityLabel";

    @NotNull
    public static final String BARCODE_BELOW_POLICIES = "barcodeBelowPolicies";

    @NotNull
    public static final String BLOCKED_FOR_TRANSFER_DUE_TO_FP_BOOKING = "blockedForTransferDueToFpBooking";

    @NotNull
    public static final String BLOCKED_STATUS_HEADER = "blockedStatusHeader";

    @NotNull
    public static final String BLOCKED_STATUS_MESSAGING = "blockedStatusMessaging";

    @NotNull
    public static final String BLOCKOUT_CALENDAR_BLOCKED_OUT = "blockoutCalendarBlockedOut";

    @NotNull
    public static final String BLOCKOUT_CALENDAR_GOOD_TO_GO = "blockoutCalendarGoodToGo";

    @NotNull
    public static final String BLOCKOUT_CALENDAR_LEGEND_INFO_TEXT = "blockoutCalendarLegendInfoText";

    @NotNull
    public static final String BLOCKOUT_CALENDAR_TITLE = "blockoutCalendarTitle";

    @NotNull
    public static final String BOTTOM_BARCODE_DESCRIPTION = "bottomBarcodeDescription";

    @NotNull
    public static final String BUTTON_LABEL = "buttonLabel";

    @NotNull
    public static final String BUTTON_URL = "buttonUrl";

    @NotNull
    public static final String BUY_ANNUAL_PASSES_NAVIGATION_CTA = "buyAnnualPassesNavigationCTA";

    @NotNull
    public static final String BUY_TICKETS_NAVIGATION_CTA = "buyTicketsNavigationCTA";

    @NotNull
    public static final String CANCEL_DIALOG_BUTTON = "cancelDialogButton";

    @NotNull
    public static final String CATEGORIES = "categories";

    @NotNull
    public static final String CERT_WALLET_CTA_OR_MODULE = "certWalletCtaOrModule";

    @NotNull
    public static final String CHANGE_TICKET_LABEL = "changeTicketLabel";

    @NotNull
    public static final String CLOSE_MENU_ACCESSIBILITY_LABEL = "closeMenuAccessibilityLabel";

    @NotNull
    public static final String CONFIRM_DIALOG_BUTTON = "confirmDialogButton";

    @NotNull
    public static final String CURRENT_ENTITLEMENT = "{{currentEntitlement}}";

    @NotNull
    public static final String DAYS_FORMATTER = "daysFormatter";

    @NotNull
    public static final String DAYS_REMAINING_LABEL = "daysRemainingLabel";

    @NotNull
    public static final String DEFAULT = "default";

    @NotNull
    public static final String DELETE_ERROR_MESSAGE = "deleteErrorMessage";

    @NotNull
    public static final String DELETE_ERROR_MESSAGE_NUMBER = "deleteErrorMessageNumber";

    @NotNull
    public static final String DELETE_PASS_DIALOG_TITLE = "deletePassDialogTitle";

    @NotNull
    public static final String DELETE_PASS_LABEL = "deletePassLabel";

    @NotNull
    public static final String DELETE_TICKET_DIALOG_TITLE = "deleteTicketDialogTitle";

    @NotNull
    public static final String DELETE_TICKET_LABEL = "deleteTicketLabel";

    @NotNull
    public static final String DESCRIPTION = "description";

    @NotNull
    public static final String DISCLAIMER_ANNUAL_PASS = "disclaimerAnnualPass";

    @NotNull
    public static final String DISCLAIMER_MAIN_ENTRANCE_PASS = "disclaimerMainEntrancePass";

    @NotNull
    public static final String DISCLAIMER_NBA_EXPERIENCE = "disclaimerNBAExperience";

    @NotNull
    public static final String DISCLAIMER_PARKING = "disclaimerParking";

    @NotNull
    public static final String DISCLAIMER_SPECIAL_EVENT = "disclaimerSpecialEvent";

    @NotNull
    public static final String DISCLAIMER_THEME_PARK = "disclaimerThemePark";

    @NotNull
    public static final String DISCLAIMER_WATER_PARK = "disclaimerWaterPark";

    @NotNull
    public static final String EMPTY_TICKETS_AND_PASSES_MESSAGE = "emptyTicketsAndPassesMessage";

    @NotNull
    public static final String EPCOT_AFTER_4 = "epcotAfter4";

    @NotNull
    public static final String EXCH_CERT_DAYS_REMAINING_LABEL = "exchCertDaysRemainingLabel";

    @NotNull
    public static final String EXCH_CERT_TEXT_COLOR = "exchCertTextColor";

    @NotNull
    public static final String EXPIRED_TICKET = "expiredTicket";

    @NotNull
    public static final String EXPIRES_DATE_LABEL = "expiresDateLabel";

    @NotNull
    public static final String FILTER_CATEGORIES = "filterCategories";

    @NotNull
    public static final String FILTER_PRODUCT_TYPES = "filterProductTypes";

    @NotNull
    public static final String FILTER_SKU = "filterSKU";

    @NotNull
    public static final String FILTER_STATUS = "filterStatus";

    @NotNull
    public static final String FOOTER = "footer";

    @NotNull
    public static final String FUTURE_VALID_START_DATE = "futureValidStartDate";

    @NotNull
    public static final String GROUP_EXCLUDE_LIST = "groupExcludeList";

    @NotNull
    public static final String GUEST_BLOCKED_FOR_TRANSFER = "guestBlockedForTransfer";

    @NotNull
    public static final String HEADER = "header";

    @NotNull
    public static final String HIDE_MRM_FOR_SHARED_ENTITLEMENTS = "hideMrmForSharedEntitlements";

    @NotNull
    public static final String HIDE_PARK_RESERVATION_SHARED_ENTITLEMENTS = "hideParkReservationsForSharedEntitlements";

    @NotNull
    public static final String ICON = "icon";

    @NotNull
    public static final String IMAGE_URL = "imageUrl";

    @NotNull
    public static final CouchbaseResourceConstants INSTANCE = new CouchbaseResourceConstants();

    @NotNull
    public static final String KEYWORD_END_DATE = "{{endDate}}";

    @NotNull
    public static final String KEYWORD_EXPIRATION_DATE = "{{expirationDate}}";

    @NotNull
    public static final String KEYWORD_MAX_ALLOWED = "{{maxAllowed}}";

    @NotNull
    public static final String KEYWORD_NUMBER = "{{number}}";

    @NotNull
    public static final String KEYWORD_NUM_DAYS = "{{numDays}}";

    @NotNull
    public static final String KEYWORD_RENEWABLE_AP_COUNT = "{{renewableAPCount}}";

    @NotNull
    public static final String KEYWORD_START_DATE = "{{startDate}}";

    @NotNull
    public static final String KEYWORD_USE_COUNT = "[useCount]";

    @NotNull
    public static final String LEGACY_ADMISSION_CALENDAR_LABEL = "legacyPassCalendarCtaLabel";

    @NotNull
    public static final String LEGACY_PASSES_LIST = "legacyPassesList";

    @NotNull
    public static final String LEGACY_PASS_CALENDAR_CTA_URL = "legacyPassCalendarCtaUrl";

    @NotNull
    public static final String LINKING_PROGRESS_LABEL = "linkingProgressLabel";

    @NotNull
    public static final String LINK_TICKETS_AND_PASSES = "linkTicketsandPasses";

    @NotNull
    public static final String LINK_URL = "linkUrl";

    @NotNull
    public static final String LOADING_LABEL = "loadingLabel";

    @NotNull
    public static final String MAGIC_MOBILE_BANNER_DAYS_FROM_START = "magicMobileBannerDaysFromStart";

    @NotNull
    public static final String MAGIC_MOBILE_BANNER_EXCLUDE_LIST = "magicMobileBannerExcludeList";

    @NotNull
    public static final String MAIN_ENTRANCE_PASS = "main-entrance-pass";

    @NotNull
    public static final String MAIN_ENTRANCE_PASS_DETAIL_TITLE = "mainEntrancePassDetailTitle";

    @NotNull
    public static final String MAKE_PARK_RESERVATION_LABEL = "makeParkReservationLabel";

    @NotNull
    public static final String MAKE_PARK_RESERVATION_URL = "makeParkReservationUrl";

    @NotNull
    public static final String MAKE_RESERVATION_LABEL = "makeReservationLabel";

    @NotNull
    public static final String MEDIA_READINESS_MODULE = "mediaReadinessModule";

    @NotNull
    public static final String MEP_CALENDAR_LABEL = "mepCalendarLabel";

    @NotNull
    public static final String MEP_PARK_ENTRY_DESCRIPTION = "mepParkEntryDescription";

    @NotNull
    public static final String MEP_PARK_ENTRY_MESSAGE = "mepParkEntryMessage";

    @NotNull
    public static final String MEP_PRINT_TICKET_DESCRIPTION = "mepPrintTicketDescription";

    @NotNull
    public static final String MEP_PRINT_TICKET_MESSAGE = "mepPrintTicketMessage";

    @NotNull
    public static final String MEP_REPLACEMENT_LABEL = "mepReplacementLabel";

    @NotNull
    public static final String MIN_SECONDS_REFRESH = "minSecondsBetweenEntitlementRefresh";

    @NotNull
    public static final String MISSED_DATE_ICON = "missedDateIcon";

    @NotNull
    public static final String MISSED_DATE_LABEL = "missedDateLabel";

    @NotNull
    public static final String MULTIPLE_ADMISSION_HEADER = "multipleAdmissionsHeader";

    @NotNull
    public static final String MULTIPLE_RESERVATIONS_HEADER = "multipleReservationsHeader";

    @NotNull
    public static final String NAME = "name";

    @NotNull
    public static final String NAVIGATION_TITLE = "navigationTitle";

    @NotNull
    public static final String NETWORK_CONNECTION_ENTITLEMENT = "networkConnectionEntitlement";

    @NotNull
    public static final String NO_ADMISSIONS = "noAdmissions";

    @NotNull
    public static final String NO_BLOCKOUT_DATES_OR_RESERVATIONS = "noBlockoutDatesOrReservations";

    @NotNull
    public static final String NO_DAYS = "noDays";

    @NotNull
    public static final String NO_DAYS_REMAINING = "noDaysRemaining";

    @NotNull
    public static final String NO_INTERNET_ERROR_MESSAGE = "noInternetErrorMessage";

    @NotNull
    public static final String NO_RESERVATIONS = "noReservations";

    @NotNull
    public static final String NUM_DAYS = "[numDays]";

    @NotNull
    public static final String OGA_LABEL = "ogaLabel";

    @NotNull
    public static final String OGA_NO_VISITS_REMAINING_LABEL = "ogaNoVisitsRemainingLabel";

    @NotNull
    public static final String OGA_VISITS_REMAINING_LABEL = "ogaVisitsRemainingLabel";

    @NotNull
    public static final String OGA_VISIT_REMAINING_LABEL = "ogaVisitRemainingLabel";

    @NotNull
    public static final String ONE_DAY = "oneDay";

    @NotNull
    public static final String OPEN_MENU_ACCESSIBILITY_LABEL = "openMenuAccessibilityLabel";

    @NotNull
    public static final String OTHER_ERROR = "otherError";

    @NotNull
    public static final String PAGINATION_FORMATTER = "paginationFormatter";

    @NotNull
    public static final String PARKS = "parks";

    @NotNull
    public static final String PARK_HOURS_LABEL = "parkHoursLabel";

    @NotNull
    public static final String PASSPORT_DETAIL_ITEM_DESCRIPTION1 = "passportDetailItemDescription1";

    @NotNull
    public static final String PASSPORT_DETAIL_ITEM_DESCRIPTION2 = "passportDetailItemDescription2";

    @NotNull
    public static final String PASSPORT_DETAIL_ITEM_DESCRIPTION3 = "passportDetailItemDescription3";

    @NotNull
    public static final String PASSPORT_DETAIL_ITEM_TITLE1 = "passportDetailItemTitle1";

    @NotNull
    public static final String PASSPORT_DETAIL_ITEM_TITLE2 = "passportDetailItemTitle2";

    @NotNull
    public static final String PASSPORT_DETAIL_ITEM_TITLE3 = "passportDetailItemTitle3";

    @NotNull
    public static final String PASSPORT_DETAIL_TITLE = "passportDetailTitle";

    @NotNull
    public static final String PLATINUM = "platinum";

    @NotNull
    public static final String PLATINUM_PLUS = "platinumPlus";

    @NotNull
    public static final String POLICIES_EXCLUDE_LIST = "policiesExcludeList";

    @NotNull
    public static final String PREFIX_ADD_ON_LABEL = "prefixAddOnLabel";

    @NotNull
    public static final String PREFIX_ADD_ON_MULTI_LABEL = "prefixAddOnMultiLabel";

    @NotNull
    public static final String PRODUCT_INSTANCES = "productInstances";

    @NotNull
    public static final String PULL_TO_REFRESH_TITLE = "pullToRefreshTitle";

    @NotNull
    public static final String REASSIGN_DESCRIPTION = "reassignDescription";

    @NotNull
    public static final String REASSIGN_PASS_LABEL = "reassignPassLabel";

    @NotNull
    public static final String REASSIGN_TICKET_LABEL = "reassignTicketLabel";

    @NotNull
    public static final String REBOOK = "rebook";

    @NotNull
    public static final String RECIPIENT_SAME_AS_OWNER = "recipientSameAsOwner";

    @NotNull
    public static final String RECIPIENT_TOO_MANY_TICKERATED_TICKETS = "recipientTooManyTickeratedTickets";

    @NotNull
    public static final String REFRESH_PROGRESS_ACCESSIBILITY_LABEL = "refreshProgressAccessibilityLabel";

    @NotNull
    public static final String RESERVATIONS_DETAILS = "reservationsDetails";

    @NotNull
    public static final String RESERVATIONS_DETAILS_RESERVATIONS_EMPTY_MESSAGE = "reservationsEmptyMessage";

    @NotNull
    public static final String RESERVATIONS_PARK_NAME_ALL = "reservationsParkNameALL";

    @NotNull
    public static final String RESERVATIONS_PARK_NAME_DCA = "reservationsParkNameDCA";

    @NotNull
    public static final String RESERVATIONS_PARK_NAME_DLR = "reservationsParkNameDLR";

    @NotNull
    public static final String RESERVATIONS_TITLE = "reservationsTitle";

    @NotNull
    public static final String RESERVATION_EDIT_BUTTON_TEXT = "reservationEditButtonText";

    @NotNull
    public static final String RESERVATION_INELIGIBLE_MESSAGE = "reservationIneligibleMessage";

    @NotNull
    public static final String RESERVATION_SERVICE_UNAVAILABLE_MESSAGE = "reservationServiceUnavailableMessage";

    @NotNull
    public static final String RESERVATION_VIEW_OR_CANCEL_BUTTON = "reservationViewOrCancelButton";

    @NotNull
    public static final String RESERVE_DAYS_LABEL = "reserveDaysLabel";

    @NotNull
    public static final String RESORT_PACKAGE_ENTITLEMENT_LABEL = "resortPackageEntitlementLabel";

    @NotNull
    public static final String SEE_IMPORTANT_DETAILS_LABEL = "seeImportantDetailsLabel";

    @NotNull
    public static final String SIGNATURE_PLUS = "signaturePlus";

    @NotNull
    public static final String SINGLE_ADMISSION_HEADER = "singleAdmissionHeader";

    @NotNull
    public static final String SINGLE_RESERVATION_HEADER = "singleReservationHeader";

    @NotNull
    public static final String SKUS = "skus";

    @NotNull
    public static final String STANDARDIZED_POLICY_FORMAT = "standardizedPolicyFormat";

    @NotNull
    public static final String STARTING_AT = "startingAt";

    @NotNull
    public static final String SUBGROUP_EXCLUDE_LIST = "subgroupExcludeList";

    @NotNull
    public static final String TEMPORARY_EXPIRATION_DATE = "temporaryExpirationDate";

    @NotNull
    public static final String TEMPORARY_EXPIRES_DATE_LABEL = "temporaryExpiresDateLabel";

    @NotNull
    public static final String THEME_PARKS_LABEL = "themeParksLabel";

    @NotNull
    public static final String THEME_PARK_DAYS_REMAINING_LABEL = "themeParkDaysRemainingLabel";

    @NotNull
    public static final String THEME_PARK_DAY_REMAINING_LABEL = "themeParkDayRemainingLabel";

    @NotNull
    public static final String THEME_PARK_NO_DAYS_REMAINING_LABEL = "themeParkNoDaysRemainingLabel";

    @NotNull
    public static final String TITLE = "title";

    @NotNull
    public static final String TOTAL_ENTITLEMENT = "{{totalEntitlement}}";

    @NotNull
    public static final String UPGRADE_PASS_DURING_RENEWAL_WINDOW = "upgradePassDuringRenewalWindow";

    @NotNull
    public static final String UPGRADE_TICKET_LABEL = "upgradeTicketLabel";

    @NotNull
    public static final String URL = "url";

    @NotNull
    public static final String USED_DATE_ICON = "usedDateIcon";

    @NotNull
    public static final String USED_DATE_LABEL = "usedDateLabel";

    @NotNull
    public static final String USED_TICKET = "usedTicket";

    @NotNull
    public static final String USED_TIMES_FOR_TNP = "usedTimesForTnP";

    @NotNull
    public static final String USED_TIMES_LABEL = "usedTimesLabel";

    @NotNull
    public static final String USED_TIME_LABEL = "usedTimeLabel";

    @NotNull
    public static final String USE_PASS_LABEL = "usePassLabel";

    @NotNull
    public static final String USE_TICKET_LABEL = "useTicketLabel";

    @NotNull
    public static final String VALID_DATE_LABEL = "validDateLabel";

    @NotNull
    public static final String VALID_RANGE_FORMATTER = "validRangeFormatter";

    @NotNull
    public static final String VALID_RANGE_LABEL = "validRangeLabel";

    @NotNull
    public static final String VALID_THROUGH_LABEL = "validThroughLabel";

    @NotNull
    public static final String WALLET_LABEL_ANDROID = "walletLabelAndroid";

    @NotNull
    public static final String WATER_PARKS = "waterParks";

    @NotNull
    public static final String WATER_PARKS_AFTER_2 = "waterParksAfter2";

    @NotNull
    public static final String WITHOUT_END_DATE_LINK_TEXT = "withoutEndDateLinkText";

    @NotNull
    public static final String WITHOUT_END_DATE_MESSAGE = "withoutEndDateMessage";

    @NotNull
    public static final String WITH_END_DATE_LINK_TEXT = "withEndDateLinkText";

    @NotNull
    public static final String WITH_END_DATE_MESSAGE = "withEndDateMessage";

    @NotNull
    public static final String WPS_OGA_LABEL = "wpsOgaLabel";

    @NotNull
    public static final String WPS_OGA_NO_VISITS_REMAINING_LABEL = "wpsOgaNoVisitsRemainingLabel";

    @NotNull
    public static final String WPS_OGA_VISITS_REMAINING_LABEL = "wpsOgaVisitsRemainingLabel";

    @NotNull
    public static final String WPS_OGA_VISIT_REMAINING_LABEL = "wpsOgaVisitRemainingLabel";

    @NotNull
    public static final String WP_DAYS_REMAINING_LABEL = "wpDaysRemainingLabel";

    @NotNull
    public static final String WP_DAY_REMAINING_LABEL = "wpDayRemainingLabel";

    @NotNull
    public static final String WP_LABEL = "wpLabel";

    @NotNull
    public static final String WP_NO_DAYS_REMAINING_LABEL = "wpNoDaysRemainingLabel";

    private CouchbaseResourceConstants() {
    }
}

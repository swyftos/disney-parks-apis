package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.ViewGroup;
import com.disney.cruise.disneycruise.adapters.delegates.viewholder.DateElementViewHolder;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: DateElementDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/DateElementDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/disney/cruise/disneycruise/adapters/delegates/viewholder/DateElementViewHolder;", "", "<init>", "()V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "date", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateElementDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateElementDelegate.kt\ncom/disney/cruise/disneycruise/adapters/delegates/DateElementDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
public final class DateElementDelegate implements Delegate<DateElementViewHolder, String> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public DateElementViewHolder onCreateViewHolder(ViewGroup parent) {
        return new DateElementViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(DateElementViewHolder holder, String date) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(date, "date");
        holder.bind(date);
    }
}

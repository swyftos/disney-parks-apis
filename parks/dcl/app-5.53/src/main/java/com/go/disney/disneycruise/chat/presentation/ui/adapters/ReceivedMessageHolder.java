package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.go.disney.disneycruise.chat.utils.HtmlHelper;
import com.go.disney.disneycruise.common.ext.TextViewUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReceivedMessageHolder extends RecyclerView.ViewHolder {
    private TextView messageSender;
    private TextView messageText;

    public ReceivedMessageHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R$layout.chat_receive_message_view, parent, false));
        this.messageText = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.message_text);
        this.messageSender = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.message_sender);
    }

    public void bind(ChatItemMessage item) {
        String message = item.getMessage();
        if (message == null) {
            return;
        }
        CharSequence emojis = ChatUtils.parseEmojis(this.messageSender.getContext(), HtmlHelper.processHtml(message));
        if (Message.Type.groupchat.name().equals(item.getChatType())) {
            this.messageSender.setVisibility(item.isLastMessageOwner().booleanValue() ? 8 : 0);
            this.messageSender.setText(item.getNickNameFrom());
            View view = ((RecyclerView.ViewHolder) this).itemView;
            view.setContentDescription(view.getResources().getString(R$string.accessibility_message_sent_by, emojis, item.getNickNameFrom()));
        } else {
            this.messageSender.setVisibility(8);
        }
        TextViewUtils.enableLinks(this.messageText, emojis, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.ReceivedMessageHolder$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$bind$1((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$bind$1(final String str) {
        final Context context = this.messageText.getContext();
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(com.go.disney.disneycruise.R$string.misc_openInBrowser);
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(com.go.disney.disneycruise.R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.ReceivedMessageHolder$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ReceivedMessageHolder.$r8$lambda$TFBJT0DTg1oSvbIbg137gWtJiY0(str, context, dialogInterface, i);
            }
        });
        builder.show();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void $r8$lambda$TFBJT0DTg1oSvbIbg137gWtJiY0(String str, Context context, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        context.startActivity(intent);
    }
}

package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;

/* JADX INFO: loaded from: classes5.dex */
public class ChangePreferencesLaterFragment extends DclFragment {
    private OnInteractionListener listener;

    public interface OnInteractionListener {
        void onBeginChattingButtonClicked();
    }

    public static ChangePreferencesLaterFragment newInstance() {
        return new ChangePreferencesLaterFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnInteractionListener) {
            this.listener = (OnInteractionListener) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnInteractionListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_change_preferences_later, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R$id.begin_chatting_button).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.ChangePreferencesLaterFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        this.listener.onBeginChattingButtonClicked();
    }
}

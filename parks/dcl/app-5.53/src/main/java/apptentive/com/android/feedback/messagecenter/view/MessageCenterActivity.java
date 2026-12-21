package apptentive.com.android.feedback.messagecenter.view;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.messagecenter.R;
import apptentive.com.android.feedback.messagecenter.utils.MessageCenterEvents;
import apptentive.com.android.feedback.messagecenter.view.custom.AttachmentBottomSheet;
import apptentive.com.android.feedback.messagecenter.view.custom.MessageCenterAttachmentThumbnailView;
import apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.SystemUtils;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.serialization.json.JsonException;
import apptentive.com.android.ui.ApptentiveViewModelActivity;
import apptentive.com.android.ui.HideSoftKeyboardKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textview.MaterialTextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: MessageCenterActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020)H\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020)H\u0002J\u0010\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\u0013H\u0002J\b\u00108\u001a\u00020\u0013H\u0002J\b\u00109\u001a\u00020)H\u0016J\u0012\u0010:\u001a\u00020)2\b\u0010;\u001a\u0004\u0018\u00010<H\u0014J\u0010\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u0004H\u0016J\u0010\u0010?\u001a\u00020\u00132\u0006\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020)H\u0014J\b\u0010C\u001a\u00020)H\u0014J\b\u0010D\u001a\u00020)H\u0002J\b\u0010E\u001a\u00020)H\u0002J\u001a\u0010F\u001a\u00020)2\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R#\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u001c0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u001c0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R#\u0010!\u001a\n \r*\u0004\u0018\u00010\f0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0011\u001a\u0004\b\"\u0010\u000fR\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/MessageCenterActivity;", "Lapptentive/com/android/feedback/messagecenter/view/BaseMessageCenterActivity;", "()V", "actionMenu", "Landroid/view/Menu;", "attachmentButton", "Landroid/widget/ImageView;", "attachmentsLayout", "Landroid/widget/LinearLayout;", "composerErrorView", "Landroid/widget/TextView;", "draftSharedPrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getDraftSharedPrefs", "()Landroid/content/SharedPreferences;", "draftSharedPrefs$delegate", "Lkotlin/Lazy;", "hasScrolled", "", "messageList", "Landroidx/recyclerview/widget/RecyclerView;", "messageListAdapter", "Lapptentive/com/android/feedback/messagecenter/view/MessageListAdapter;", AlertTestTags.MESSAGE_TEXT, "Landroid/widget/EditText;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "rootLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "selectImage", "sendButton", "sharedPrefsPush", "getSharedPrefsPush", "sharedPrefsPush$delegate", "topAppBar", "Lcom/google/android/material/appbar/MaterialToolbar;", "topAppBarTitle", "Lcom/google/android/material/textview/MaterialTextView;", "addObservers", "", "clearNotifications", "convertDpToPx", "", "dp", "dispatchTouchEvent", TextModalViewModel.CODE_POINT_EVENT, "Landroid/view/MotionEvent;", "getAttachmentView", "Lapptentive/com/android/feedback/messagecenter/view/custom/MessageCenterAttachmentThumbnailView;", "file", "Lapptentive/com/android/feedback/model/Message$Attachment;", "getPushNotificationPermission", "handleDraftMessage", "shouldSave", "isKeyboardOpen", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateOptionsMenu", "menu", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onResume", "onStop", "scrollRecyclerToFirstUnreadOrLastItem", "setListeners", "updateMessageListAdapter", "messageViewData", "", "Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterActivity extends BaseMessageCenterActivity {
    private Menu actionMenu;
    private ImageView attachmentButton;
    private LinearLayout attachmentsLayout;
    private TextView composerErrorView;
    private boolean hasScrolled;
    private RecyclerView messageList;
    private MessageListAdapter messageListAdapter;
    private EditText messageText;
    private final ActivityResultLauncher<String> requestPermissionLauncher;
    private ConstraintLayout rootLayout;
    private final ActivityResultLauncher<String> selectImage;
    private ImageView sendButton;
    private MaterialToolbar topAppBar;
    private MaterialTextView topAppBarTitle;

    /* JADX INFO: renamed from: draftSharedPrefs$delegate, reason: from kotlin metadata */
    private final Lazy draftSharedPrefs = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$draftSharedPrefs$2
        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m118invoke() {
            return this.this$0.getSharedPreferences(FileUtil.INSTANCE.getDraftStorageName(), 0);
        }
    });

    /* JADX INFO: renamed from: sharedPrefsPush$delegate, reason: from kotlin metadata */
    private final Lazy sharedPrefsPush = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$sharedPrefsPush$2
        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m121invoke() {
            return this.this$0.getSharedPreferences("APPTENTIVE", 0);
        }
    });

    public MessageCenterActivity() {
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.GetContent(), new ActivityResultCallback() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda6
            public final void onActivityResult(Object obj) {
                MessageCenterActivity.selectImage$lambda$1(this.f$0, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…l\n            )\n        }");
        this.selectImage = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda7
            public final void onActivityResult(Object obj) {
                MessageCenterActivity.requestPermissionLauncher$lambda$2(((Boolean) obj).booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResul…)\n            }\n        }");
        this.requestPermissionLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    private final SharedPreferences getDraftSharedPrefs() {
        return (SharedPreferences) this.draftSharedPrefs.getValue();
    }

    private final SharedPreferences getSharedPrefsPush() {
        return (SharedPreferences) this.sharedPrefsPush.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void selectImage$lambda$1(MessageCenterActivity messageCenterActivity, Uri uri) {
        Unit unit;
        Intrinsics.checkNotNullParameter(messageCenterActivity, "this$0");
        if (uri != null) {
            messageCenterActivity.getViewModel().addAttachment(messageCenterActivity, uri);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            messageCenterActivity.getViewModel().onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_ATTACHMENT_CANCEL(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$2(boolean z) {
        if (z) {
            Log.d(LogTags.INSTANCE.getPUSH_NOTIFICATION(), "Push notifications allowed");
        } else {
            Log.w(LogTags.INSTANCE.getPUSH_NOTIFICATION(), "Push notifications denied");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity, apptentive.com.android.ui.ApptentiveViewModelActivity, apptentive.com.android.ui.ApptentiveActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.apptentive_activity_message_center);
        try {
            ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.apptentive_root);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(R.id.apptentive_root)");
            this.rootLayout = constraintLayoutFindViewById;
            MaterialToolbar materialToolbarFindViewById = findViewById(R.id.apptentive_toolbar);
            Intrinsics.checkNotNullExpressionValue(materialToolbarFindViewById, "findViewById(R.id.apptentive_toolbar)");
            this.topAppBar = materialToolbarFindViewById;
            MaterialTextView materialTextViewFindViewById = findViewById(R.id.apptentive_message_center_title);
            Intrinsics.checkNotNullExpressionValue(materialTextViewFindViewById, "findViewById(R.id.apptentive_message_center_title)");
            this.topAppBarTitle = materialTextViewFindViewById;
            View viewFindViewById = findViewById(R.id.apptentive_composer_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.apptentive_composer_text)");
            this.messageText = (EditText) viewFindViewById;
            View viewFindViewById2 = findViewById(R.id.apptentive_composer_attachments_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.appten…poser_attachments_layout)");
            this.attachmentsLayout = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = findViewById(R.id.apptentive_attachment_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.apptentive_attachment_button)");
            this.attachmentButton = (ImageView) viewFindViewById3;
            View viewFindViewById4 = findViewById(R.id.apptentive_send_message_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.apptentive_send_message_button)");
            this.sendButton = (ImageView) viewFindViewById4;
            RecyclerView recyclerViewFindViewById = findViewById(R.id.apptentive_message_list);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(R.id.apptentive_message_list)");
            this.messageList = recyclerViewFindViewById;
            View viewFindViewById5 = findViewById(R.id.apptentive_composer_error);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.apptentive_composer_error)");
            this.composerErrorView = (TextView) viewFindViewById5;
            setTitle(getViewModel().getTitle());
            Toolbar toolbar = this.topAppBar;
            Toolbar toolbar2 = null;
            if (toolbar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topAppBar");
                toolbar = null;
            }
            toolbar.setTitle("");
            TextView textView = this.topAppBarTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topAppBarTitle");
                textView = null;
            }
            textView.setText(getViewModel().getTitle());
            EditText editText = this.messageText;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
                editText = null;
            }
            editText.setHint(getViewModel().getComposerHint());
            this.messageListAdapter = new MessageListAdapter(getViewModel());
            RecyclerView recyclerView = this.messageList;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageList");
                recyclerView = null;
            }
            RecyclerView.Adapter adapter = this.messageListAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
            MessageListAdapter messageListAdapter = this.messageListAdapter;
            if (messageListAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                messageListAdapter = null;
            }
            messageListAdapter.submitList(getViewModel().buildMessageViewDataModel(), new Runnable() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    MessageCenterActivity.onCreate$lambda$3(this.f$0);
                }
            });
            RecyclerView recyclerView2 = this.messageList;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageList");
                recyclerView2 = null;
            }
            recyclerView2.setItemAnimator((RecyclerView.ItemAnimator) null);
            Toolbar toolbar3 = this.topAppBar;
            if (toolbar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topAppBar");
            } else {
                toolbar2 = toolbar3;
            }
            setSupportActionBar(toolbar2);
            addObservers();
            setListeners();
            getPushNotificationPermission();
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Error in onCreate", e);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(MessageCenterActivity messageCenterActivity) {
        Intrinsics.checkNotNullParameter(messageCenterActivity, "this$0");
        messageCenterActivity.scrollRecyclerToFirstUnreadOrLastItem();
    }

    private final void addObservers() {
        LiveData<Boolean> exitStream = getViewModel().getExitStream();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity.addObservers.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                Unit unit;
                Intrinsics.checkNotNullExpressionValue(bool, "exit");
                if (bool.booleanValue()) {
                    if (MessageCenterActivity.this.isTaskRoot()) {
                        Intent launchIntentForPackage = MessageCenterActivity.this.getPackageManager().getLaunchIntentForPackage(MessageCenterActivity.this.getPackageName());
                        if (launchIntentForPackage != null) {
                            MessageCenterActivity.this.startActivity(Intent.makeMainActivity(launchIntentForPackage.getComponent()));
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            MessageCenterActivity.this.finish();
                            return;
                        }
                        return;
                    }
                    MessageCenterActivity.this.finish();
                }
            }
        };
        exitStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                MessageCenterActivity.addObservers$lambda$4(function1, obj);
            }
        });
        LiveData<Boolean> clearMessageStream = getViewModel().getClearMessageStream();
        final Function1<Boolean, Unit> function2 = new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity.addObservers.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JsonException {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) throws JsonException {
                Intrinsics.checkNotNullExpressionValue(bool, "clearMessage");
                if (bool.booleanValue()) {
                    EditText editText = MessageCenterActivity.this.messageText;
                    RecyclerView recyclerView = null;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
                        editText = null;
                    }
                    editText.getText().clear();
                    LinearLayout linearLayout = MessageCenterActivity.this.attachmentsLayout;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("attachmentsLayout");
                        linearLayout = null;
                    }
                    linearLayout.removeAllViews();
                    MessageCenterActivity.this.handleDraftMessage(true);
                    MessageListAdapter messageListAdapter = MessageCenterActivity.this.messageListAdapter;
                    if (messageListAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                        messageListAdapter = null;
                    }
                    int itemCount = messageListAdapter.getItemCount() - 1;
                    if (itemCount >= 0) {
                        RecyclerView recyclerView2 = MessageCenterActivity.this.messageList;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("messageList");
                        } else {
                            recyclerView = recyclerView2;
                        }
                        recyclerView.smoothScrollToPosition(itemCount);
                    }
                }
            }
        };
        clearMessageStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                MessageCenterActivity.addObservers$lambda$5(function2, obj);
            }
        });
        LiveData<List<Message.Attachment>> draftAttachmentsStream = getViewModel().getDraftAttachmentsStream();
        final Function1<List<? extends Message.Attachment>, Unit> function3 = new Function1<List<? extends Message.Attachment>, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity.addObservers.3
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<Message.Attachment>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<Message.Attachment> list) {
                LinearLayout linearLayout = MessageCenterActivity.this.attachmentsLayout;
                ImageView imageView = null;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("attachmentsLayout");
                    linearLayout = null;
                }
                linearLayout.removeAllViews();
                Intrinsics.checkNotNullExpressionValue(list, "attachments");
                MessageCenterActivity messageCenterActivity = MessageCenterActivity.this;
                for (Message.Attachment attachment : list) {
                    LinearLayout linearLayout2 = messageCenterActivity.attachmentsLayout;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("attachmentsLayout");
                        linearLayout2 = null;
                    }
                    linearLayout2.addView(messageCenterActivity.getAttachmentView(attachment));
                }
                List list2 = (List) MessageCenterActivity.this.getViewModel().getDraftAttachmentsStream().getValue();
                if (list2 == null || list2.size() != 4) {
                    ImageView imageView2 = MessageCenterActivity.this.attachmentButton;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("attachmentButton");
                        imageView2 = null;
                    }
                    imageView2.setEnabled(true);
                    ImageView imageView3 = MessageCenterActivity.this.attachmentButton;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("attachmentButton");
                    } else {
                        imageView = imageView3;
                    }
                    imageView.setAlpha(1.0f);
                    return;
                }
                ImageView imageView4 = MessageCenterActivity.this.attachmentButton;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("attachmentButton");
                    imageView4 = null;
                }
                imageView4.setEnabled(false);
                ImageView imageView5 = MessageCenterActivity.this.attachmentButton;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("attachmentButton");
                } else {
                    imageView = imageView5;
                }
                imageView.setAlpha(0.5f);
            }
        };
        draftAttachmentsStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                MessageCenterActivity.addObservers$lambda$6(function3, obj);
            }
        });
        LiveData<MessageCenterViewModel.ValidationDataModel> errorMessagesStream = getViewModel().getErrorMessagesStream();
        final Function1<MessageCenterViewModel.ValidationDataModel, Unit> function4 = new Function1<MessageCenterViewModel.ValidationDataModel, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity.addObservers.4
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MessageCenterViewModel.ValidationDataModel) obj);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void invoke(MessageCenterViewModel.ValidationDataModel validationDataModel) {
                MessageListAdapter messageListAdapter = MessageCenterActivity.this.messageListAdapter;
                TextView textView = null;
                if (messageListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                    messageListAdapter = null;
                }
                messageListAdapter.setEmailError(validationDataModel.getEmailError());
                MessageListAdapter messageListAdapter2 = MessageCenterActivity.this.messageListAdapter;
                if (messageListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                    messageListAdapter2 = null;
                }
                messageListAdapter2.setNameError(validationDataModel.getNameError());
                if (validationDataModel.getMessageError()) {
                    TextView textView2 = MessageCenterActivity.this.composerErrorView;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("composerErrorView");
                        textView2 = null;
                    }
                    textView2.setVisibility(0);
                    TextView textView3 = MessageCenterActivity.this.composerErrorView;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("composerErrorView");
                    } else {
                        textView = textView3;
                    }
                    textView.setText(MessageCenterActivity.this.getString(R.string.apptentive_message_validation_error));
                    return;
                }
                TextView textView4 = MessageCenterActivity.this.composerErrorView;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("composerErrorView");
                    textView4 = null;
                }
                textView4.setVisibility(8);
                EditText editText = MessageCenterActivity.this.messageText;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
                    editText = null;
                }
                editText.setError(null);
            }
        };
        errorMessagesStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                MessageCenterActivity.addObservers$lambda$7(function4, obj);
            }
        });
        LiveData<List<MessageViewData>> newMessages = getViewModel().getNewMessages();
        final Function1<List<? extends MessageViewData>, Unit> function5 = new Function1<List<? extends MessageViewData>, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity.addObservers.5
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<MessageViewData>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<MessageViewData> list) {
                MessageCenterActivity.this.updateMessageListAdapter(list);
            }
        };
        newMessages.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                MessageCenterActivity.addObservers$lambda$8(function5, obj);
            }
        });
        LiveData<Bitmap> avatarBitmapStream = getViewModel().getAvatarBitmapStream();
        final Function1<Bitmap, Unit> function6 = new Function1<Bitmap, Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity.addObservers.6
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap) {
                MessageCenterActivity.updateMessageListAdapter$default(MessageCenterActivity.this, null, 1, null);
            }
        };
        avatarBitmapStream.observe(this, new Observer() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                MessageCenterActivity.addObservers$lambda$9(function6, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$5(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$6(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$7(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$8(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$9(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void updateMessageListAdapter$default(MessageCenterActivity messageCenterActivity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        messageCenterActivity.updateMessageListAdapter(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMessageListAdapter(List<MessageViewData> messageViewData) {
        View view = this.messageList;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageList");
            view = null;
        }
        view.setVisibility(0);
        MessageListAdapter messageListAdapter = this.messageListAdapter;
        if (messageListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
            messageListAdapter = null;
        }
        if (messageViewData == null) {
            messageViewData = getViewModel().buildMessageViewDataModel();
        }
        messageListAdapter.submitList(messageViewData, new Runnable() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                MessageCenterActivity.updateMessageListAdapter$lambda$10(this.f$0);
            }
        });
        if (getViewModel().shouldHideProfileIcon()) {
            return;
        }
        Menu menu = this.actionMenu;
        MenuItem menuItemFindItem = menu != null ? menu.findItem(R.id.action_profile) : null;
        if (menuItemFindItem == null) {
            return;
        }
        menuItemFindItem.setVisible(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMessageListAdapter$lambda$10(MessageCenterActivity messageCenterActivity) {
        Intrinsics.checkNotNullParameter(messageCenterActivity, "this$0");
        messageCenterActivity.scrollRecyclerToFirstUnreadOrLastItem();
        messageCenterActivity.getViewModel().handleUnreadMessages();
    }

    private final void setListeners() {
        Toolbar toolbar = this.topAppBar;
        View view = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topAppBar");
            toolbar = null;
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MessageCenterActivity.setListeners$lambda$11(this.f$0, view2);
            }
        });
        ImageView imageView = this.sendButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MessageCenterActivity.setListeners$lambda$12(this.f$0, view2);
            }
        });
        EditText editText = this.messageText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
            editText = null;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$setListeners$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                TextView textView = this.this$0.composerErrorView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("composerErrorView");
                    textView = null;
                }
                textView.setVisibility(8);
            }
        });
        ImageView imageView2 = this.attachmentButton;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentButton");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JsonException {
                MessageCenterActivity.setListeners$lambda$14(this.f$0, view2);
            }
        });
        View view2 = this.rootLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
        } else {
            view = view2;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$$ExternalSyntheticLambda12
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                MessageCenterActivity.setListeners$lambda$15(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setListeners$lambda$11(MessageCenterActivity messageCenterActivity, View view) {
        Intrinsics.checkNotNullParameter(messageCenterActivity, "this$0");
        messageCenterActivity.getViewModel().exitMessageCenter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setListeners$lambda$12(MessageCenterActivity messageCenterActivity, View view) {
        Intrinsics.checkNotNullParameter(messageCenterActivity, "this$0");
        View currentFocus = messageCenterActivity.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        Intrinsics.checkNotNullExpressionValue(view, "it");
        HideSoftKeyboardKt.hideSoftKeyboard(view);
        EditText editText = null;
        MessageListAdapter messageListAdapter = null;
        if (messageCenterActivity.getViewModel().getShouldCollectProfileData()) {
            MessageCenterViewModel viewModel = messageCenterActivity.getViewModel();
            EditText editText2 = messageCenterActivity.messageText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
                editText2 = null;
            }
            String string = editText2.getText().toString();
            MessageListAdapter messageListAdapter2 = messageCenterActivity.messageListAdapter;
            if (messageListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                messageListAdapter2 = null;
            }
            String profileName = messageListAdapter2.getProfileName();
            MessageListAdapter messageListAdapter3 = messageCenterActivity.messageListAdapter;
            if (messageListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
            } else {
                messageListAdapter = messageListAdapter3;
            }
            viewModel.sendMessage(string, profileName, messageListAdapter.getProfileEmail());
            return;
        }
        MessageCenterViewModel viewModel2 = messageCenterActivity.getViewModel();
        EditText editText3 = messageCenterActivity.messageText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
        } else {
            editText = editText3;
        }
        MessageCenterViewModel.sendMessage$default(viewModel2, editText.getText().toString(), null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setListeners$lambda$14(MessageCenterActivity messageCenterActivity, View view) throws JsonException {
        Intrinsics.checkNotNullParameter(messageCenterActivity, "this$0");
        messageCenterActivity.handleDraftMessage(true);
        messageCenterActivity.selectImage.launch("image/*");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setListeners$lambda$15(MessageCenterActivity messageCenterActivity) {
        Intrinsics.checkNotNullParameter(messageCenterActivity, "this$0");
        if (messageCenterActivity.isKeyboardOpen() && messageCenterActivity.getViewModel().isProfileViewVisible()) {
            RecyclerView recyclerView = messageCenterActivity.messageList;
            MessageListAdapter messageListAdapter = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageList");
                recyclerView = null;
            }
            MessageListAdapter messageListAdapter2 = messageCenterActivity.messageListAdapter;
            if (messageListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
            } else {
                messageListAdapter = messageListAdapter2;
            }
            recyclerView.smoothScrollToPosition(messageListAdapter.getItemCount() - 1);
        }
    }

    private final boolean isKeyboardOpen() {
        Rect rect = new Rect();
        View view = this.rootLayout;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            view = null;
        }
        view.getWindowVisibleDisplayFrame(rect);
        View view3 = this.rootLayout;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
        } else {
            view2 = view3;
        }
        return view2.getRootView().getHeight() - rect.bottom > MathKt.roundToInt(convertDpToPx(50.0f));
    }

    private final float convertDpToPx(float dp) {
        return TypedValue.applyDimension(1, dp, getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final MessageCenterAttachmentThumbnailView getAttachmentView(final Message.Attachment file) {
        MessageCenterAttachmentThumbnailView messageCenterAttachmentThumbnailView = new MessageCenterAttachmentThumbnailView(this, null);
        messageCenterAttachmentThumbnailView.setAttachmentView(file, new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$getAttachmentView$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m119invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m119invoke() {
                String originalName = file.getOriginalName();
                String localFilePath = file.getLocalFilePath();
                final MessageCenterActivity messageCenterActivity = this;
                final Message.Attachment attachment = file;
                AttachmentBottomSheet attachmentBottomSheet = new AttachmentBottomSheet(originalName, localFilePath, new Function0<Unit>() { // from class: apptentive.com.android.feedback.messagecenter.view.MessageCenterActivity$getAttachmentView$1$1$bottomSheet$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m120invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m120invoke() {
                        messageCenterActivity.getViewModel().removeAttachment(attachment);
                    }
                });
                if (this.getSupportFragmentManager().findFragmentByTag(AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_TAG) == null) {
                    attachmentBottomSheet.show(this.getSupportFragmentManager(), AttachmentBottomSheet.APPTENTIVE_ATTACHMENT_BOTTOMSHEET_TAG);
                }
            }
        });
        return messageCenterAttachmentThumbnailView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleDraftMessage(boolean shouldSave) throws JsonException {
        MessageListAdapter messageListAdapter = null;
        List listEmptyList = null;
        if (shouldSave) {
            SharedPreferences.Editor editorEdit = getDraftSharedPrefs().edit();
            EditText editText = this.messageText;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
                editText = null;
            }
            Editable text = editText.getText();
            SharedPreferences.Editor editorPutString = editorEdit.putString("message.text", text != null ? text.toString() : null);
            MessageListAdapter messageListAdapter2 = this.messageListAdapter;
            if (messageListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                messageListAdapter2 = null;
            }
            SharedPreferences.Editor editorPutString2 = editorPutString.putString("profile.name", messageListAdapter2.getProfileName());
            MessageListAdapter messageListAdapter3 = this.messageListAdapter;
            if (messageListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                messageListAdapter3 = null;
            }
            SharedPreferences.Editor editorPutString3 = editorPutString2.putString("profile.email", messageListAdapter3.getProfileEmail());
            List<Message.Attachment> list = (List) getViewModel().getDraftAttachmentsStream().getValue();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Message.Attachment attachment : list) {
                    String json = attachment.hasLocalFile() ? JsonConverter.INSTANCE.toJson(attachment) : null;
                    if (json != null) {
                        arrayList.add(json);
                    }
                }
                listEmptyList = arrayList;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            editorPutString3.putStringSet("message.attachments", CollectionsKt.toSet(listEmptyList)).apply();
            return;
        }
        String string = getDraftSharedPrefs().getString("message.text", null);
        EditText editText2 = this.messageText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AlertTestTags.MESSAGE_TEXT);
            editText2 = null;
        }
        if (string == null) {
            string = "";
        }
        editText2.setText(string);
        Set<String> stringSet = getDraftSharedPrefs().getStringSet("message.attachments", new LinkedHashSet());
        if (stringSet == null) {
            stringSet = SetsKt.emptySet();
        }
        Collection collection = (Collection) getViewModel().getDraftAttachmentsStream().getValue();
        if ((collection == null || collection.isEmpty()) && !stringSet.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (String str : stringSet) {
                JsonConverter jsonConverter = JsonConverter.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(str, "it");
                Object objFromJson = jsonConverter.fromJson(str, Message.Attachment.class);
                Message.Attachment attachment2 = objFromJson instanceof Message.Attachment ? (Message.Attachment) objFromJson : null;
                if (attachment2 != null) {
                    arrayList2.add(attachment2);
                }
            }
            getViewModel().addAttachments(arrayList2);
        }
        if (getViewModel().isProfileViewVisible()) {
            String string2 = getDraftSharedPrefs().getString("profile.name", "");
            String string3 = getDraftSharedPrefs().getString("profile.email", "");
            MessageListAdapter messageListAdapter4 = this.messageListAdapter;
            if (messageListAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
                messageListAdapter4 = null;
            }
            messageListAdapter4.updateEmail(string3);
            MessageListAdapter messageListAdapter5 = this.messageListAdapter;
            if (messageListAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
            } else {
                messageListAdapter = messageListAdapter5;
            }
            messageListAdapter.updateName(string2);
        }
    }

    private final void scrollRecyclerToFirstUnreadOrLastItem() {
        MessageCenterViewModel viewModel = getViewModel();
        MessageListAdapter messageListAdapter = this.messageListAdapter;
        RecyclerView recyclerView = null;
        if (messageListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
            messageListAdapter = null;
        }
        List<MessageViewData> currentList = messageListAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "messageListAdapter.currentList");
        int firstUnreadMessagePosition = viewModel.getFirstUnreadMessagePosition(currentList);
        MessageListAdapter messageListAdapter2 = this.messageListAdapter;
        if (messageListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageListAdapter");
            messageListAdapter2 = null;
        }
        int itemCount = messageListAdapter2.getItemCount() - 1;
        if ((itemCount < 0 || this.hasScrolled) && firstUnreadMessagePosition < 0) {
            return;
        }
        this.hasScrolled = true;
        RecyclerView recyclerView2 = this.messageList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageList");
        } else {
            recyclerView = recyclerView2;
        }
        if (firstUnreadMessagePosition < 0) {
            firstUnreadMessagePosition = itemCount;
        }
        recyclerView.scrollToPosition(firstUnreadMessagePosition);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void getPushNotificationPermission() {
        if (getSharedPrefsPush().getInt("pushProvider", -1) == -1 || getSharedPrefsPush().getString("pushToken", null) == null || getApplicationInfo().targetSdkVersion < 33 || SystemUtils.INSTANCE.hasPermission(this, "android.permission.POST_NOTIFICATIONS")) {
            return;
        }
        Log.d(LogTags.INSTANCE.getPUSH_NOTIFICATION(), "Requesting push notification");
        this.requestPermissionLauncher.launch("android.permission.POST_NOTIFICATIONS");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void clearNotifications() {
        Object systemService = getApplicationContext().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(Apptentive.APPTENTIVE_NOTIFICATION_ID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (event.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof TextView) {
                ((TextView) currentFocus).clearFocus();
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(event);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity
    protected void onResume() throws MissingProviderException, JsonException {
        super.onResume();
        getViewModel().onMessageViewStatusChanged(true);
        handleDraftMessage(false);
        clearNotifications();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.ui.ApptentiveActivity
    protected void onStop() throws MissingProviderException, JsonException {
        handleDraftMessage(true);
        getViewModel().onMessageViewStatusChanged(false);
        super.onStop();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.actionMenu = menu;
        getMenuInflater().inflate(R.menu.message_center_action, menu);
        if (!getViewModel().shouldHideProfileIcon()) {
            return true;
        }
        Menu menu2 = this.actionMenu;
        MenuItem menuItemFindItem = menu2 != null ? menu2.findItem(R.id.action_profile) : null;
        if (menuItemFindItem == null) {
            return true;
        }
        menuItemFindItem.setVisible(false);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != R.id.action_profile) {
            return true;
        }
        getViewModel().onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_PROFILE_OPEN(), MapsKt.mapOf(new Pair[]{TuplesKt.to("required", Boolean.valueOf(getViewModel().isProfileRequired())), TuplesKt.to("trigger", "button")}));
        Intent intent = new Intent((Context) this, (Class<?>) ProfileActivity.class);
        intent.putExtra(ApptentiveViewModelActivity.EXTRA_LOCAL_DARK_MODE, getDelegate().getLocalNightMode());
        intent.addFlags(603979776);
        startActivity(intent);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003e  */
    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        Unit unit;
        getViewModel().onMessageCenterEvent(MessageCenterEvents.INSTANCE.getEVENT_NAME_CANCEL(), MapsKt.mapOf(TuplesKt.to("cause", "back_button")));
        if (isTaskRoot()) {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                startActivity(Intent.makeMainActivity(launchIntentForPackage.getComponent()));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                finish();
            }
        } else {
            finish();
        }
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }
}

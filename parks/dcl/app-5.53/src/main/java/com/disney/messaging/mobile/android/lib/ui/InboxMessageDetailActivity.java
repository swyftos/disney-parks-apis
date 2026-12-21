package com.disney.messaging.mobile.android.lib.ui;

import android.app.ActionBar;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.disney.messaging.mobile.android.lib.R$id;
import com.disney.messaging.mobile.android.lib.R$layout;
import com.disney.messaging.mobile.android.lib.R$menu;
import com.disney.messaging.mobile.android.lib.R$string;
import com.disney.messaging.mobile.android.lib.R$style;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.manager.UmInboxManager;
import com.disney.messaging.mobile.android.lib.manager.UmManagerProvider;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessage;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessageHeader;
import com.disney.messaging.mobile.android.lib.ui.util.UIUtils;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class InboxMessageDetailActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;
    private String confirmationDialogMessage;
    private String confirmationDialogNegativeBttn;
    private String confirmationDialogPositiveBttn;
    private String confirmationDialogTitle;
    private String errorDialogTitle;
    private String inboxDomainId;
    private UmInboxManager inboxManager = UmManagerProvider.getUmInboxManager();
    private String messageId;
    private int positionInListView;
    private View progressBarView;
    private WebView webView;

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public static void start(Context context, String str, String str2, String str3, boolean z, int i) {
        Intent intent = new Intent(context, (Class<?>) InboxMessageDetailActivity.class);
        intent.putExtra("readOnly", z);
        intent.putExtra("inboxDomain", str);
        intent.putExtra("messageId", str2);
        intent.putExtra("position", i);
        intent.putExtra("subject", str3);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("InboxMessageDetailActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "InboxMessageDetailActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "InboxMessageDetailActivity#onCreate", (ArrayList) null);
        }
        setActivityTheme();
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.messageId = intent.getStringExtra("messageId");
        this.positionInListView = intent.getIntExtra("position", 0);
        this.inboxDomainId = intent.getStringExtra("inboxDomain");
        setUpActionBar();
        setContentView(R$layout.activity_inbox_message_detail);
        setUpWebView();
        fetchInboxMessageDetailsTask(this.messageId);
        setupText();
        TraceMachine.exitMethod();
    }

    private void setActivityTheme() {
        setTheme(R$style.InboxDetailsTheme);
    }

    private void setupText() {
        this.errorDialogTitle = getString(R$string.error_dialog_title);
        this.confirmationDialogTitle = getString(R$string.delete_confirmation_dialog_title);
        this.confirmationDialogPositiveBttn = getString(R$string.delete_confirmation_dialog_positive_btt);
        this.confirmationDialogNegativeBttn = getString(R$string.delete_confirmation_dialog_negative_bttn);
        this.confirmationDialogMessage = getString(R$string.delete_confirmation_dialog_message);
    }

    private void hideDeleteButtonIfItemIsReadOnly(MenuItem menuItem) {
        menuItem.setVisible(!getIntent().getBooleanExtra("readOnly", true));
    }

    private void setUpWebView() {
        WebView webView = (WebView) findViewById(R$id.webview);
        this.webView = webView;
        webView.setWebViewClient(new WebViewClient() { // from class: com.disney.messaging.mobile.android.lib.ui.InboxMessageDetailActivity.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                webView2.setVisibility(0);
            }
        });
    }

    private void setUpActionBar() {
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setTitle(getIntent().getStringExtra("subject"));
        }
    }

    private void fetchInboxMessageDetailsTask(String str) {
        this.progressBarView = findViewById(R$id.progressBar);
        Callback<InboxMessage> callback = new Callback<InboxMessage>() { // from class: com.disney.messaging.mobile.android.lib.ui.InboxMessageDetailActivity.2
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(InboxMessage inboxMessage) {
                InboxMessageDetailActivity.this.generateHtmlForMessageDetail(inboxMessage);
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError umError) {
                if (InboxMessageDetailActivity.this.progressBarView != null) {
                    InboxMessageDetailActivity.this.progressBarView.setVisibility(8);
                }
                InboxMessageDetailActivity.this.onFailureFromCallback(umError);
            }
        };
        String str2 = this.inboxDomainId;
        if (str2 == null) {
            this.inboxManager.fetchItemDetails(str, callback);
        } else {
            this.inboxManager.fetchItemDetails(str2, str, callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateHtmlForMessageDetail(InboxMessage inboxMessage) {
        String content = inboxMessage.getContent();
        setViewMode(this.webView);
        this.webView.loadDataWithBaseURL("", content, "text/html", "", "");
    }

    private void setViewMode(WebView webView) {
        webView.getSettings().setBuiltInZoomControls(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFailureFromCallback(RuntimeException runtimeException) {
        UIUtils.showDialog(this.errorDialogTitle, runtimeException.getMessage(), this);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            finish();
            return true;
        }
        if (itemId == R$id.delete) {
            createConfirmationDeleteDialog();
            return true;
        }
        if (itemId == R$id.markAsUnread) {
            UIUtils.showPleaseWaitDialog(this);
            markMessageAsUnread(this.messageId);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    private void createConfirmationDeleteDialog() {
        new AlertDialog.Builder(this).setTitle(this.confirmationDialogTitle).setMessage(this.confirmationDialogMessage).setPositiveButton(this.confirmationDialogPositiveBttn, new DialogInterface.OnClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.InboxMessageDetailActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                InboxListView.getInboxAdapter().removeMessage(InboxMessageDetailActivity.this.messageId);
                InboxMessageDetailActivity.this.finish();
            }
        }).setNegativeButton(this.confirmationDialogNegativeBttn, new DialogInterface.OnClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.InboxMessageDetailActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).create().show();
    }

    private void markMessageAsUnread(String str) {
        Callback<Void> callback = new Callback<Void>() { // from class: com.disney.messaging.mobile.android.lib.ui.InboxMessageDetailActivity.5
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Void r1) {
                InboxMessageDetailActivity.this.refreshRow();
                InboxMessageDetailActivity.this.finish();
                UIUtils.dismissPleaseWaitDialog();
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError umError) {
                InboxMessageDetailActivity.this.onFailureFromCallback(umError);
            }
        };
        String str2 = this.inboxDomainId;
        if (str2 == null) {
            this.inboxManager.markMessage(str, false, callback);
        } else {
            this.inboxManager.markMessage(str2, str, false, callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshRow() {
        InboxMessageHeader inboxMessageHeader = (InboxMessageHeader) InboxListView.getInboxAdapter().getItem(this.positionInListView);
        inboxMessageHeader.markAsUnread();
        InboxListView.getInboxAdapter().refreshRow(inboxMessageHeader);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.inbox, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R$id.markAsUnread).setVisible(true);
        hideDeleteButtonIfItemIsReadOnly(menu.findItem(R$id.delete));
        return super.onPrepareOptionsMenu(menu);
    }
}

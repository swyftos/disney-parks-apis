package com.go.disney.disneycruise.onboard.feature.di;

import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.onboard.feature.notifications.OnBoardPNHelper;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclOnBoardComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardComponentScope
@Component(dependencies = {ChatComponent.class}, modules = {DclOnBoardModule.class})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/di/DclOnBoardComponent;", "", "provideOnBoardPNHelper", "Lcom/go/disney/disneycruise/onboard/feature/notifications/OnBoardPNHelper;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DclOnBoardComponent {
    OnBoardPNHelper provideOnBoardPNHelper();
}

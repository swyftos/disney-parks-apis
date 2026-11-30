package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: VirtualAssistantComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Component(dependencies = {DclCommonsComponent.class}, modules = {VirtualAssistantModule.class})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/di/VirtualAssistantComponent;", "", "provideVirtualAssistantManager", "Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VirtualAssistantComponent {
    VirtualAssistantManager provideVirtualAssistantManager();
}

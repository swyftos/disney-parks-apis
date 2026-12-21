package io.cucumber.android.runner;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.test.runner.AndroidJUnitRunner;
import io.cucumber.junit.CucumberAndroidJUnitArguments;
import io.cucumber.junit.CucumberArgumentsProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class CucumberAndroidJUnitRunner extends AndroidJUnitRunner implements CucumberArgumentsProvider {
    private CucumberAndroidJUnitArguments cucumberJUnitRunnerCore;

    public void onCreate(Bundle bundle) {
        CucumberAndroidJUnitArguments cucumberAndroidJUnitArguments = new CucumberAndroidJUnitArguments(bundle);
        this.cucumberJUnitRunnerCore = cucumberAndroidJUnitArguments;
        super.onCreate(cucumberAndroidJUnitArguments.processArgs());
    }

    @Override // io.cucumber.junit.CucumberArgumentsProvider
    @NonNull
    public CucumberAndroidJUnitArguments getArguments() {
        return this.cucumberJUnitRunnerCore;
    }
}

package io.cucumber.junit;

import cucumber.runtime.model.CucumberFeature;
import gherkin.ast.Feature;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.ParentRunner;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class AndroidFeatureRunner extends ParentRunner<AndroidPickleRunner> {
    private final List children;
    private final CucumberFeature cucumberFeature;

    public AndroidFeatureRunner(Class<?> cls, CucumberFeature cucumberFeature, List<AndroidPickleRunner> list) throws InitializationError {
        super(cls);
        this.cucumberFeature = cucumberFeature;
        this.children = list;
    }

    public String getName() {
        Feature feature = this.cucumberFeature.getGherkinFeature().getFeature();
        return feature.getKeyword() + ": " + feature.getName();
    }

    protected List<AndroidPickleRunner> getChildren() {
        return this.children;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Description describeChild(AndroidPickleRunner androidPickleRunner) {
        return androidPickleRunner.getDescription();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void runChild(AndroidPickleRunner androidPickleRunner, RunNotifier runNotifier) {
        androidPickleRunner.run(runNotifier);
    }
}

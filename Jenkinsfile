@Library('jenkins-shared-libs')_

try {
    default_ms_pipeline {
        buildType = 'gradle'
        imageName = 'td-user-svc'
        serviceName = "${imageName}"
        testCommandList = ['gradle build --no-daemon --console plain']
    }
} catch (err) {
    echo "Exception: ${err}"

    /* Rethrow to fail the Pipeline properly */
    throw err
}

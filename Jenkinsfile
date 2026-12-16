#!/usr/bin/env groovy
// Modified by the Simple Backups Fabric project in 2026. Adapted from upstream SimpleBackups; Apache-2.0.

pipeline {
    agent any
    tools {
        jdk 'java17'
    }
    stages {
        stage('Build') {
            steps {
                sh 'chmod +x gradlew'
                sh './gradlew build'
            }
        }

        stage('Archive artifacts') {
            steps {
                echo 'Archive'
                archiveArtifacts 'build/libs*/*.jar'
            }
        }
    }
}

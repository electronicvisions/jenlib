/**
 * Create a list of all apps available for a given apptainer container.
 *
 * @param containerPath Path to the container in question. {@code null} leads to the default path being used.
 * @return list of apps in a given apptainer container
 */
List<String> call(String containerPath) {
	String containerImage = containerPath ?: getDefaultContainerPath()

	// modern apptainer versions (starting 3.4) and all apptainer versions do not support the apps subcommand anymore
	// examples:
	// apptainer version 1.3.6
	// apptainer version 3.1.0-rc2.37.ge3f4c52
	if (jesh(script: "apptainer --version", returnStdout: true).contains("apptainer")) {
		return jesh(script: "apptainer -s inspect --list-apps $containerImage", returnStdout: true).split("\n").collect { it.trim() }
	} else {
		return jesh(script: "apptainer apps $containerImage", returnStdout: true).split("\n").collect { it.trim() }
	}
}

List<String> call() {
	call(null)
}

# Contributing to Universal ATAK Plugin

We love your input! We want to make contributing to the Universal ATAK Plugin as easy and transparent as possible, whether it's:

- Reporting a bug
- Discussing the current state of the code
- Submitting a fix
- Proposing new features
- Becoming a maintainer

## Development Process

We use GitHub to host code, to track issues and feature requests, as well as accept pull requests.

### Pull Requests

Pull requests are the best way to propose changes to the codebase. We actively welcome your pull requests:

1. Fork the repo and create your branch from `main`.
2. If you've added code that should be tested, add tests.
3. If you've changed APIs, update the documentation.
4. Ensure the test suite passes.
5. Make sure your code lints.
6. Issue that pull request!

### Coding Standards

- **Java Style**: Follow standard Android/Java conventions
- **ATAK Compatibility**: Maintain compatibility with ATAK 5.3.0+
- **Logging**: Use comprehensive logging for debugging
- **Documentation**: Comment complex logic and public methods
- **Error Handling**: Implement proper error handling and fallbacks

### Example Code Style

```java
public class ExampleClass {
    private static final String TAG = "ExampleClass";
    
    /**
     * Example method with proper documentation
     * @param parameter Description of parameter
     * @return Description of return value
     */
    public boolean exampleMethod(String parameter) {
        try {
            // Implementation with proper logging
            Log.d(TAG, "Processing parameter: " + parameter);
            
            // Your logic here
            
            return true;
            
        } catch (Exception e) {
            Log.e(TAG, "Error in exampleMethod", e);
            return false;
        }
    }
}
```

## Issue Reporting

We use GitHub issues to track public bugs. Report a bug by [opening a new issue](https://github.com/yourusername/universal-atak-plugin/issues); it's that easy!

### Write Bug Reports With Detail

**Great Bug Reports** tend to have:

- A quick summary and/or background
- Steps to reproduce
  - Be specific!
  - Give sample code if you can
- What you expected would happen
- What actually happens
- Notes (possibly including why you think this might be happening, or stuff you tried that didn't work)

### Bug Report Template

```markdown
**Describe the bug**
A clear and concise description of what the bug is.

**To Reproduce**
Steps to reproduce the behavior:
1. Go to '...'
2. Click on '....'
3. Scroll down to '....'
4. See error

**Expected behavior**
A clear and concise description of what you expected to happen.

**Screenshots**
If applicable, add screenshots to help explain your problem.

**Environment:**
 - ATAK Version: [e.g. 5.3.0]
 - Android Version: [e.g. Android 14]
 - Plugin Version: [e.g. 1.0.0]

**Additional context**
Add any other context about the problem here.
```

## Feature Requests

We welcome feature requests! Please provide:

- **Use Case**: Describe the problem you're trying to solve
- **Proposed Solution**: How you think it should work
- **Alternatives**: Other solutions you've considered
- **Additional Context**: Screenshots, mockups, etc.

## Development Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/universal-atak-plugin.git
   cd universal-atak-plugin
   ```

2. **Set up development environment**
   - Android Studio 2023.1+
   - Android SDK API 35
   - Java 11+

3. **Configure local properties**
   ```bash
   cp template.local.properties local.properties
   # Edit local.properties with your specific paths
   ```

4. **Build and test**
   ```bash
   ./gradlew clean
   ./gradlew assembleCivDebug
   ./complete_build_test.sh
   ```

## Testing Guidelines

### Unit Tests
- Add unit tests for new functionality
- Maintain test coverage above 80%
- Use descriptive test names

```java
@Test
public void testPluginInitializationWithValidContext() {
    // Test implementation
}
```

### Integration Tests
- Test ATAK integration points
- Verify UI functionality
- Test error handling paths

### Manual Testing
- Test on real ATAK environment
- Verify plugin loading and registration
- Test UI interactions

## Documentation

### Code Documentation
- Document all public methods
- Include usage examples for complex functionality
- Update README.md for new features

### API Documentation
- Document any public APIs
- Include parameter descriptions
- Provide usage examples

## Licensing

By contributing, you agree that your contributions will be licensed under the Apache 2.0 License.

## References

- [ATAK Developer Documentation](https://www.civtak.org/)
- [Android Development Best Practices](https://developer.android.com/guide)
- [Java Style Guide](https://google.github.io/styleguide/javaguide.html)

## Questions?

Don't hesitate to ask questions by opening an issue with the "question" label.
